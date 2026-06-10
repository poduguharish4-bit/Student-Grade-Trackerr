# CodeAlpha Student Grade Tracker

A robust console-based Java application built to manage student records, track academic scores, and display complete statistical reports.

## Features
- **Add Student Records**: Input names and corresponding grades (0-100 scale).
- **Summary Report**: Interactive tabular display of all student records.
- **Statistical Analytics**: Calculations for:
  - **Class Average Grade**
  - **Highest Score** (and identifying which students earned it)
  - **Lowest Score** (and identifying which students earned it)
- **Edit/Update Grades**: Modify grades for existing students dynamically.
- **Remove Records**: Delete student profiles easily.
- **Input Validation**: Gracefully handles incorrect inputs (such as non-numeric grades or empty student names).

## Prerequisites
- Java SE Development Kit (JDK) 17 or higher.

## Compilation & Run Instructions

To compile the source code:
```powershell
javac src/StudentGradeTracker.java -d bin
```

To run the compiled application:
```powershell
java -cp bin CodeAlpha_StudentGradeTracker.src.StudentGradeTracker
```
