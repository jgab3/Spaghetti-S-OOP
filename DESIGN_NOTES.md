# Design Notes

## Requirements mapped to the implementation

| Assignment requirement | Implementation |
|---|---|
| Multi-file Java project | One public class or interface per file under `src/edu/university/` |
| Replace the bloated interface | `UniversityEntity` and `AbstractCourseEntity` share common state and course behavior; `BillingAccount` and `AdminUpdatable` expose optional capabilities |
| Encapsulation | Private fields; validated methods; read-only roster view |
| Safe polymorphism | Menu checks capabilities with `instanceof` before casting to capability interfaces; no concrete record-class casts |
| Preserve payments on reassessment | `BillingLedger` tracks the current assessment and cumulative payments already applied |
| Preserve console operations | List/register, enroll/drop, assessment and award, payment, record/clearance, special updates, exit |
| No external libraries | Standard JDK only |

## Topology rationale

The legacy interface required all five record types to expose the same operations, even though course, billing, and administrative behaviors differ. The refactor uses `UniversityEntity` for shared identity and record actions. `AbstractCourseEntity` composes a `CourseRoster` and implements `CourseEnrollee`. All five current record categories inherit that course capability and implement `BillingAccount`. GraduateStudent, InternationalExchangeStudent, and TeachingAssistant also implement `AdminUpdatable`

This is a small inheritance-plus-composition design. `CourseRoster` contains structured `Course` records. The shared base avoids repeating identity fields, while subtype methods retain category-specific rules. Each billing account composes a `BillingLedger`, which tracks current assessments and cumulative applied payments. Reassessing a bill does not restore payments already applied.

## Class diagram (text form)

```text
UniversityEntity (abstract)
└── AbstractCourseEntity (abstract, implements CourseEnrollee)
    ├── RegularUndergrad implements BillingAccount
    ├── GraduateStudent implements BillingAccount, AdminUpdatable
    ├── InternationalExchangeStudent implements BillingAccount, AdminUpdatable
    ├── TeachingAssistant implements BillingAccount, AdminUpdatable
    └── ExternalAuditor implements BillingAccount

AbstractCourseEntity ── has ── CourseRoster ── contains ── Course
UniversitySystem ── stores ── UniversityEntity
UniversitySystem ── checks capabilities ── BillingAccount / AdminUpdatable
```

## Policies and corrected defects

The category-specific assessment behaviors are implemented in each class: undergraduate per-unit tuition and percentage discount; graduate per-unit tuition and flat research grant; exchange administration fee plus a percentage-discounted foreign-student surcharge; teaching-assistant per-unit tuition offset by monthly stipend but floored at zero; and auditor flat fee per audited course with partner discount. Administrative updates are available for thesis topic, validated visa status, and TA stipend.

The exchange-student formula follows the starter's intended surcharge discount: the PHP 5,000 administration fee remains fixed while the discount rate applies to the PHP 7,500 surcharge. `BillingLedger` preserves paid amounts across reassessment. Teaching-assistant assessments cannot become negative. Payment amounts must be finite and greater than zero; overpayments apply only up to the balance due and do not carry forward as credit.

The starter stored course display strings and subtracted three units on every drop. Structured `Course` values now ensure actual units are removed. The menu rejects malformed numeric input and invalid record indexes. Exchange visa status accepts only ACTIVE or EXPIRED, and an active visa is required to enroll and clear. Wrong-type administrative actions are filtered before selection and safely rejected if called directly.

## Evaluation considerations

The code is organized by domain type and capability, making entity-specific policy easier to locate. The console controller still coordinates prompts, menu flow, record storage, and orchestration, so a larger version could extract services and persistence. The in-memory list is lost at exit. Monetary values use `double`, and should use `BigDecimal` with explicit rounding in a real billing application.
