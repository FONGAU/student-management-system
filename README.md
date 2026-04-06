# 🎓 Student Management System

> **Software Engineering Practical Work** — A console-based CRUD application built in Java for managing student records with file-based persistence.

---

## 📋 Table of Contents

- [Objectives](#objectives)
- [Problem Statement](#problem-statement)
- [System Requirements](#system-requirements)
- [System Design](#system-design)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Testing](#testing)
- [Challenges & Solutions](#challenges--solutions)
- [Tools & Technologies](#tools--technologies)

---

## 🎯 Objectives

- To design and develop a simple software system
- To apply programming concepts (loops, functions, OOP)
- To understand the System Development Life Cycle (SDLC)
- To practice testing and debugging

---

## 📝 Problem Statement

Many schools manage student records manually, which is slow and error-prone. This system digitizes student record management through a menu-driven console application.

---

## ✅ System Requirements

### Functional Requirements

| # | Feature         | Description                          |
|---|-----------------|--------------------------------------|
| 1 | Add Student     | Register a new student record        |
| 2 | View Students   | Display all stored student records   |
| 3 | Search Student  | Find by registration number or name  |
| 4 | Update Student  | Modify existing student details      |
| 5 | Delete Student  | Remove a student record permanently  |
| 6 | Statistics      | View aggregate data (avg age, etc.)  |

### Non-Functional Requirements

- ✔ Easy to use (menu-driven interface with colored output)
- ✔ Fast response time (in-memory operations with file backup)
- ✔ Secure data handling (input validation, duplicate prevention)

---

## 🔄 System Design

### Flowchart

```
          ┌─────────┐
          │  START   │
          └────┬─────┘
               │
       ┌───────▼────────┐
       │  Display Menu   │◄──────────────┐
       └───────┬────────┘               │
               │                        │
       ┌───────▼────────┐               │
       │  User Selects   │               │
       │    Option       │               │
       └───────┬────────┘               │
               │                        │
       ┌───────▼────────┐               │
       │   Perform       │               │
       │   Operation     │──────────────┘
       │  (CRUD / Stats) │
       └───────┬────────┘
               │ (Exit)
          ┌────▼─────┐
          │   END    │
          └──────────┘
```

### Class Diagram

```
┌────────────────────┐     ┌────────────────────────┐
│    Student          │     │     StudentDAO          │
│ (model)             │     │ (dao)                   │
├────────────────────┤     ├────────────────────────┤
│ - regNo: String     │     │ - students: List        │
│ - name:  String     │     │ - DATA_FILE: String     │
│ - age:   int        │     ├────────────────────────┤
│ - course: String    │     │ + addStudent()           │
├────────────────────┤     │ + getAllStudents()       │
│ + getters/setters   │◄────│ + searchByRegNo()       │
│ + toString()        │     │ + searchByName()        │
│ + toFileString()    │     │ + updateStudent()       │
│ + fromFileString()  │     │ + deleteStudent()       │
└────────────────────┘     │ - saveToFile()          │
                            │ - loadFromFile()        │
┌────────────────────┐     └────────────────────────┘
│  InputValidator     │
│ (util)              │     ┌────────────────────────┐
├────────────────────┤     │     App                  │
│ + readString()      │     │ (main)                  │
│ + readInt()         │     ├────────────────────────┤
│ + readRegNo()       │◄────│ + main()                │
│ + confirmAction()   │     │ - addStudent()          │
└────────────────────┘     │ - viewAllStudents()     │
                            │ - searchStudent()       │
                            │ - updateStudent()       │
                            │ - deleteStudent()       │
                            │ - viewStatistics()      │
                            └────────────────────────┘
```

---

## 📁 Project Structure

```
java student management system/
├── src/
│   ├── App.java                          # Main application (menu & UI)
│   ├── model/
│   │   └── Student.java                  # Student data model (OOP)
│   ├── dao/
│   │   └── StudentDAO.java               # Data Access Object (CRUD + file I/O)
│   ├── util/
│   │   └── InputValidator.java           # Input validation utilities
│   └── test/
│       └── StudentManagementTest.java    # Automated test suite
├── bin/                                   # Compiled .class files
├── lib/                                   # External libraries (if any)
├── students.csv                           # Data storage file (auto-created)
└── README.md                              # This file
```

---

## 🚀 How to Run

### Prerequisites
- **Java JDK 8+** installed
- Terminal / Command Prompt

### Compile
```bash
javac -d bin src/model/Student.java src/dao/StudentDAO.java src/util/InputValidator.java src/App.java
```

### Run
```bash
java -cp bin App
```

### Run Tests
```bash
javac -d bin src/model/Student.java src/dao/StudentDAO.java src/util/InputValidator.java src/test/StudentManagementTest.java
java -cp bin test.StudentManagementTest
```

---

## 🧪 Testing

### Test Cases

| Test ID | Description                  | Input             | Expected Output      | Status |
|---------|------------------------------|-------------------|----------------------|--------|
| TC-01   | Add new student              | Name, Age, RegNo  | Student saved        | ✅ PASS |
| TC-02   | Reject duplicate Reg No      | Existing RegNo    | Duplicate rejected   | ✅ PASS |
| TC-03   | View all students            | —                 | List of students     | ✅ PASS |
| TC-04   | Search by valid Reg No       | REG001            | Student details      | ✅ PASS |
| TC-05   | Search by invalid Reg No     | REG999            | Not found            | ✅ PASS |
| TC-06   | Search by name keyword       | "bob"             | Matching results     | ✅ PASS |
| TC-07   | Update existing student      | REG002 + new data | Record updated       | ✅ PASS |
| TC-08   | Delete existing student      | REG003            | Record removed       | ✅ PASS |
| TC-09   | Delete non-existent student  | REG999            | Not found            | ✅ PASS |

**Result: 13/13 tests passed ✅**

---

## ⚠️ Challenges & Solutions

| Challenge                  | Solution                                              |
|----------------------------|-------------------------------------------------------|
| Handling invalid input     | `InputValidator` class with loops and try-catch       |
| Avoiding duplicate records | Check existing Reg No before insert in `StudentDAO`   |
| Managing data storage      | CSV file persistence with `saveToFile`/`loadFromFile` |
| User-friendly interface    | ANSI colored output with box-drawing characters       |

---

## 🛠 Tools & Technologies

| Tool              | Purpose                    |
|-------------------|----------------------------|
| Java (JDK 8+)    | Programming Language       |
| Git               | Version Control            |
| GitHub            | Repository Hosting         |
| VS Code           | IDE                        |
| CSV Files         | Data Persistence           |

---

## 📄 License

This project is developed as part of a Software Engineering practical assignment.
