# College Management System (Java)

A modular, object-oriented Java console application for managing college entities, academic staff, committees, departments, and publications, with automatic state persistence via `college_data.ser`.

## Core Modules (`src/Project`)
- **Domain Models:** `College`, `Department`, `Committee`, `Lecturer`, `Doctor`, `Professor`.
- **Managers:** `DepartmentsManager`, `CommitteesManager`, `LecturersManager`, `PublicationsManager`, `EntityManager`.
- **Comparators:** `CommitteeMembersComparator`, `CommitteePublicationsComperator`.
- **Exceptions:** `CollegeException`, `DuplicateEntityException`, `EntityNotFoundException`, `InvalidChairmanException`.
- **Entry Point:** `Main.java` (loads existing system state from `college_data.ser` on startup if present).

## Tech Stack
- Java (OpenJDK), OOP, Collections/Dynamic structures, Serialization (`ObjectInputStream` / `ObjectOutputStream`), IntelliJ IDEA.

## How to Run
1. Open `projectJava` in IntelliJ IDEA (JDK 17+ / 26).
2. Run `Project.Main`.

## Author
- Tahel Nisan — https://github.com/tahelnisan
