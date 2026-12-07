# Design Notes

## Requirements mapped to the implementation

| Assignment requirement | Implementation |
|---|---|
| Multi-file Java project | One public class or interface per file under `src/edu/university/` |
| Replace the bloated interface | `UniversityEntity` and `AbstractCourseEntity` share common state and course behavior; `BillingAccount` and `AdminUpdatable` expose optional capabilities |
| Encapsulation | Private fields; validated methods; read-only roster view |
| Safe polymorphism | Menu checks capabilities with `instanceof` before casting to capability interfaces; no concrete record-class casts |
| Preserve console operations | List/register, enroll/drop, assessment and award, payment, record/clearance, special updates, exit |
| No external libraries | Standard JDK only |

## Topology rationale

The legacy interface required all five record types to expose the same operations, even though course, billing, and administrative behaviors differ. The refactor uses `UniversityEntity` for shared identity and record actions. `AbstractCourseEntity` composes a `CourseRoster` and implements `CourseEnrollee`. All five current record categories inherit that course capability and implement `BillingAccount`. GraduateStudent, InternationalExchangeStudent, and TeachingAssistant also implement `AdminUpdatable`

This is a small inheritance-plus-composition design. `CourseRoster` contains structured `Course` records. The shared base avoids repeating identity fields, while subtype methods retain category-specific rules. There is no single universal interface with unrelated operations.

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

The category-specific assessment behaviors are implemented in each class: undergraduate per-unit tuition and percentage discount; graduate per-unit tuition and flat research grant; exchange administrative and foreign-student fees with a percentage discount; teaching-assistant per-unit tuition offset by monthly stipend; and auditor flat fee per audited course with partner discount. Administrative updates are available for thesis topic, visa status, and TA stipend.

One exchange billing discrepancy requires instructor confirmation. The starter attempted to discount only the PHP 7,500 surcharge, but its subsequent recalculation overwrote the discounted balance; the refactored formula applies the percentage to both the PHP 5,000 administration fee and surcharge. The manuscript documents the current formula and the difference rather than claiming exact policy preservation.

The starter stored course display strings and subtracted three units on every drop. Structured `Course` values now ensure actual units are removed. The menu rejects malformed numeric input, invalid record indexes, and nonpositive payments. Exchange students must have an active visa to enroll and clear. Wrong-type administrative actions are filtered before selection and safely rejected if called directly. A teaching assistant's calculated tuition balance may be negative when the stipend exceeds the fees; the team should confirm the intended policy.

## Evaluation considerations

The code is organized by domain type and capability, making entity-specific policy easier to locate. The console controller still coordinates prompts, menu flow, record storage, and orchestration, so a larger version could extract services and persistence. The in-memory list is lost at exit. Monetary values use `double`, and should use `BigDecimal` with explicit rounding in a real billing application. A teaching assistant's calculated tuition balance may be negative when stipend exceeds the fees; the team should confirm the intended policy.
