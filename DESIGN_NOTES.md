# Design Notes

## Requirements mapped to the implementation

| Assignment requirement | Implementation |
|---|---|
| Multi-file Java project | One public class or interface per file under `src/edu/university/` |
| Replace the bloated interface | `UniversityEntity` plus small capability interfaces: `CourseEnrollee`, `BillingAccount`, and `AdminUpdatable` |
| Encapsulation | Private fields; validated methods; read-only roster view |
| Safe polymorphism | Menu invokes capability interfaces and does not downcast entity instances |
| Preserve console operations | List/register, enroll/drop, assessment and award, payment, record/clearance, special updates, exit |
| No external libraries | Standard JDK only |

## Topology rationale

The legacy interface required all five kinds of records to expose the same operations, even though an auditor is not a tuition-paying student and an assistant has a stipend offset. The refactor uses `UniversityEntity` for shared identity and common record actions. Capabilities are separate: for example, records that can take courses implement `CourseEnrollee`; records with a ledger implement `BillingAccount`; records with special editable data implement `AdminUpdatable`.

This is a small inheritance plus composition design. `CourseRoster` composes structured course records into the entities that need them. The shared base class avoids repeating identity fields, while subtype methods retain distinct policies. There is no single universal entity interface with unrelated operations.

## Class diagram (text form)

```text
UniversityEntity (abstract)
├── RegularUndergrad implements CourseEnrollee, BillingAccount, AdminUpdatable
├── GraduateStudent implements CourseEnrollee, BillingAccount, AdminUpdatable
├── InternationalExchangeStudent implements CourseEnrollee, BillingAccount, AdminUpdatable
├── TeachingAssistant implements CourseEnrollee, BillingAccount, AdminUpdatable
└── ExternalAuditor implements CourseEnrollee, BillingAccount

CourseEnrollee ── uses ── CourseRoster ── contains ── Course
UniversitySystem ── stores ── UniversityEntity
UniversitySystem ── calls capabilities ── CourseEnrollee / BillingAccount / AdminUpdatable
```

## Retained policies and corrected defects

The five original assessment formulas and special attributes are retained: undergrad per-unit tuition and percentage discount; graduate per-unit tuition and flat research grant; exchange flat administrative and foreign-student fees with a surcharge discount; TA per-unit tuition offset by monthly stipend; and auditor flat fee per audited course with partner discount. Administrative updates remain available for thesis topic, visa status, and TA stipend.

The starter stored course display strings and subtracted three units on every drop. Structured `Course` values now ensure actual units are removed. Input and payment checks prevent invalid numbers and negative balances. Exchange students must have an active visa to enroll and to clear. Wrong-type administrative actions are filtered before selection and safely rejected if called directly.

## Evaluation considerations

The code is organized by domain type and capability, making entity-specific policy easier to locate. Capability interfaces reduce irrelevant operations and concrete casts. The console controller still coordinates prompts and menu flow, so a future version could extract a service layer and repository if the project grows. The in-memory list is not persistent, and the program is not a production billing system; monetary values use `double` to match the starter and should use `BigDecimal` in a real payment application.
