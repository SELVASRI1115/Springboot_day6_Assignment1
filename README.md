
# 🐞 Bug Tracker System

A console-based Java application to manage bugs and tasks using OOP concepts, Exception Handling, JDBC, and PostgreSQL.

---

# 🎯 Objective

Build a console-based Bug Tracker application that supports:

- Adding Bugs and Tasks
- Viewing all Issues
- Updating Bug Status
- Deleting Bugs
- PostgreSQL database integration
- Exception handling and logging

---

# 🛠️ Technologies Used

- Java 17
- Maven
- PostgreSQL
- JDBC
- VS Code

---

# 📂 Package Structure

```text
src/main/java/com/day6assignment1
│
├── App.java
│
├── dao
│   └── BugDAO.java
│
├── exceptions
│   ├── EmptyTitleException.java
│   └── InvalidSeverityException.java
│
├── models
│   ├── Issue.java
│   ├── Bug.java
│   ├── Task.java
│   └── User.java
│
├── services
│   └── IssueService.java
│
└── util
    └── DBUtil.java
````

---

# ✅ Features

* Abstract class and inheritance
* Encapsulation using private fields and getters
* Polymorphism with overridden methods
* Custom exception handling
* PostgreSQL CRUD operations
* Menu-driven console interface
* File-based error logging

---

# 🗄️ Database Setup

## Create Database

```sql
CREATE DATABASE issuetracker1;
```

## Connect Database

```sql
\c issuetracker1
```

## Create Table

```sql
CREATE TABLE bugs (

    id SERIAL PRIMARY KEY,

    title VARCHAR(100),

    severity VARCHAR(50),

    assigned_to VARCHAR(100),

    status VARCHAR(50)

);

---

# ▶️ Run the Project

## Compile

```bash
mvn clean compile
```

## Run

```bash
mvn exec:java "-Dexec.mainClass=com.day6assignment1.App"
```

---

# 📋 Menu Options

```text
1. Add Bug
2. Add Task
3. View All Issues
4. Update Bug Status
5. Delete Bug
6. Exit
```

---

# ❌ Custom Exceptions

## EmptyTitleException

Thrown when title is empty or null.

## InvalidSeverityException

Thrown when severity is not:

* Low
* Medium
* High

---

# 📝 Sample Bug

```text
ID: 101
Title: Login Issue
Assigned To: Selva
Severity: High
Status: Open
```

---

# 👨‍💻 Author

Selvasri

```
