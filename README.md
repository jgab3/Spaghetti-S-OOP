# Spaghetti-S-OOP

A standard-JDK console application that refactors the legacy university enrollment and billing system for the ITMC212 Object-Oriented Programming final project.

## Run the program

Install a JDK (Java 8 or later). From the repository root, open PowerShell and run:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Path .\src\edu\university -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out edu.university.UniversitySystem
```

The program starts with five sample records. Use the menu to list and register records, enroll or drop courses, assess tuition and apply grants, process payments, view records and clearance, and update special attributes.

## Project design

The application uses an abstract `UniversityEntity` base class and focused capability interfaces: `CourseEnrollee`, `BillingAccount`, and `AdminUpdatable`. Each record type keeps its own rules, while the menu handles entities through these capabilities instead of concrete-class downcasts. Courses are stored as structured records with their unit counts, so dropping a course removes its actual units. `BillingLedger` preserves applied payments across reassessments, caps each payment at the balance due, discounts only the exchange-student surcharge, and floors TA charges at zero.

See [DESIGN_NOTES.md](DESIGN_NOTES.md) for the class relationships, design rationale, billing rules, and evaluation considerations.

## Repository structure

```text
src/edu/university/   Java source files, including BillingLedger
DESIGN_NOTES.md       Architecture and refactoring notes
README.md             Build, run, and project overview
manuscript.zip        LaTeX manuscript source adapted from the DCS template
```

The LaTeX manuscript source is a working draft in `manuscript.zip`; import it into Overleaf to edit and compile. It still needs team metadata and final evaluation evidence. The oral presentation remains a separate final-project deliverable.
