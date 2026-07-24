# 🎓 Student Record Management System (SRMS)

A console-based **Student Record Management System** developed using **Core Java**, **JDBC**, and **Microsoft SQL Server**. The application follows a layered architecture (DAO-Service-UI) and provides authentication and complete CRUD operations for managing student records.

---

## 📌 Features

- 🔐 Admin Login Authentication
- ➕ Add Student
- 📋 View All Students
- 🔍 Search Student by ID
- ✏️ Update Student Details
- ❌ Delete Student
- 📊 Dashboard (Student Statistics)
- 💾 SQL Server Database Integration
- 🏗️ Layered Architecture (DAO → Service → UI)

---

## 🛠️ Technologies Used

- Core Java
- JDBC
- Microsoft SQL Server
- Git & GitHub
- Visual Studio Code

---

## 📂 Project Structure

```
student-record-management-system
│
├── src
│   ├── auth
│   ├── dao
│   ├── database
│   ├── model
│   ├── service
│   ├── ui
│   └── Main.java
│
├── lib
│   └── mssql-jdbc-13.4.0.jre11.jar
│
├── screenshots
│   ├── login.png
│   ├── main-menu.png
│   ├── add-student.png
│   └── view-students.png
│
├── student_record_management_system.sql
├── .gitignore
└── README.md
```

---

## 🗄️ Database

Database Name:

```
student_management_system
```

### Tables

- Student
- Admin

---

## 🚀 How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/yadlapallivishnuVardan/student-record-management-system.git
```

### 2. Open the Project

Open the project in **Visual Studio Code**.

### 3. Configure SQL Server

- Install Microsoft SQL Server.
- Create the database:

```sql
CREATE DATABASE student_management_system;
```

- Execute the SQL script:

```
student_record_management_system.sql
```

### 4. Configure Database Connection

Update the credentials in:

```
DatabaseConnection.java
```

### 5. Run the Project

Execute:

```
Main.java
```

---

## 📸 Screenshots

### 🔐 Login

![Login](screenshots/login.png)

---

### 🏠 Main Menu

![Main Menu](screenshots/main-menu.png)

---

### ➕ Add Student

![Add Student](screenshots/add-student.png)

---

### 📋 View Students

![View Students](screenshots/view-students.png)

---

## 📈 Future Enhancements

- Java Swing GUI
- Spring Boot REST API
- React Frontend
- Student Attendance Module
- Marks Management
- File Export (PDF/Excel)
- Password Encryption
- Role-Based Authentication

---

## 👨‍💻 Author

**Yadlapalli Vishnu Vardan**

- GitHub: https://github.com/yadlapallivishnuVardan

---

## ⭐ If you like this project

Give this repository a ⭐ on GitHub.
