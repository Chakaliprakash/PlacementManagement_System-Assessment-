<div align="center">

# 🎓 Campus Placement Management System

### A Java console application to organize campus recruitment workflows

[![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk)](https://www.java.com/)
[![Console App](https://img.shields.io/badge/Application-Console--Based-2563eb?style=for-the-badge)]()
[![Status](https://img.shields.io/badge/Project-Academic%20Project-16a34a?style=for-the-badge)]()

**Student Registration · Job Management · Eligibility Checking · Application Tracking**

</div>

---

## 🖼️ Project at a glance

This project provides a menu-driven Java workflow for students and placement administrators. Students can register, view jobs, check eligibility, and apply. Administrators can add jobs, review applications, update outcomes, and view placement reports.

## 🧭 How the system works

![Placement workflow](assets/placement-workflow.svg)

## 🏗️ Architecture

![System architecture](assets/system-architecture.svg)

### Project structure

```text
PlacementManagement_System-Assessment-/
├── DataLoader.txt
├── src/
│   └── placement/
│       ├── Main.java
│       ├── model/
│       │   ├── User.java
│       │   ├── Student.java
│       │   ├── Admin.java
│       │   ├── Job.java
│       │   ├── JobApplication.java
│       │   └── ApplicationStatus.java
│       ├── service/
│       │   └── PlacementService.java
│       └── util/
│           ├── DataLoader.java
│           ├── FileManager.java
│           └── FileManagerApplicationOpe.java
└── README.md
```

## ✨ Features

| Module | Capabilities |
|---|---|
| Student registration | Capture name, department, six semester marks, and skills |
| Student menu | View profile, browse jobs, apply, and view own applications |
| Eligibility | Calculate academic average and compare it with job minimum percentage |
| Duplicate check | Prevent the same student from applying to the same job more than once |
| Admin menu | View students, add jobs, view jobs and applications |
| Application review | Change application status to **SELECTED** or **REJECTED** |
| Reports | Display student, admin, job, and application totals with application details |
| Sample data | Load sample student and job records from `DataLoader.txt` |

## 🧰 Technology & concepts

- **Language:** Java
- **Programming concepts:** Object-oriented programming, inheritance, encapsulation
- **Collections:** `ArrayList`, `HashSet`, `List`, `Set`
- **Streams:** Filtering, searching, and generating next IDs
- **File handling:** Reading sample records from a text file
- **Application style:** Menu-driven console application

> **Current scope:** The repository is a console-based Java application. Its service layer keeps the active student, job, admin, and application lists in memory. The project does not currently implement a MySQL database or a deployed web frontend.

## ▶️ Run locally

### Prerequisites

- JDK installed
- Git installed
- Terminal / PowerShell

Check Java:

```bash
java -version
javac -version
```

### 1. Clone the repository

```bash
git clone https://github.com/Chakaliprakash/PlacementManagement_System-Assessment-.git
cd PlacementManagement_System-Assessment-
```

### 2. Compile the Java source files

**Windows PowerShell:**

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

**macOS / Linux:**

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

### 3. Run the application

Run from the repository root so the sample data file can be found:

```bash
java -cp out placement.Main
```

## 🧪 Try the sample scenarios

The repository includes sample records and test scenarios in `DataLoader.txt`.

| Scenario | Expected behavior |
|---|---|
| Student average: 84.17%; job requirement: 75% | Eligible to apply |
| Student average: 61.67%; job requirement: 70% | Not eligible |
| Apply twice to the same job | Second application is blocked |
| Admin changes application status | Status becomes SELECTED or REJECTED |

Sample data in `DataLoader.txt` is fictional and intended for testing.

## 🗺️ Application menus

**Main menu**
- Register Student
- Admin Menu
- Student Menu
- Exit

**Student menu**
- View My Profile
- View Jobs
- Apply for a Job
- View My Applications

**Admin menu**
- View All Students
- Add Job
- View All Jobs
- View All Applications
- Update Application Status
- View Reports

## 🚀 Future enhancements

These are ideas for future development, not features currently claimed as implemented:

- Persistent database storage with MySQL
- Web interface for students and administrators
- Secure authentication and role-based access
- Email / notification updates
- Automated unit and integration tests
- Deployment and monitoring

## 👨‍💻 Author

**Prakash Chakali**

- GitHub: [@Chakaliprakash](https://github.com/Chakaliprakash)
- Repository: [Placement Management System](https://github.com/Chakaliprakash/PlacementManagement_System-Assessment-)

---

<div align="center">

**Built with Java · Designed to make campus placement workflows more organized**

</div>
