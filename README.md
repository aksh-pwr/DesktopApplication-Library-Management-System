# Library Management System (Java + Swing + MySQL)

A desktop-based Library Management System built using Java Swing, JDBC, and MySQL.

## Technologies Used
- Java (JDK 8+)
- Swing (GUI)
- JDBC
- MySQL

## Project Structure
src/
- Application/
  - App.java
- ui/
  - LibraryManagementApp.java
  - AddMemberForm.java
  - IssueBookForm.java
  - ReturnBookForm.java
- service/
  - LibraryService.java
- dao/
  - BookDAO.java
  - MemberDAO.java
  - BorrowDAO.java
- model/
  - Book.java
  - Member.java
  - BorrowRecord.java
- db/
  - DatabaseConnection.java
## Database Setup

### Create Database
```sql
CREATE DATABASE library_db;
USE library_db;

CREATE TABLE members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20)
);

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(50),
    title VARCHAR(100),
    author VARCHAR(100),
    quantity INT,
    available INT
);

CREATE TABLE borrow_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT,
    member_id INT,
    issue_date DATE,
    due_date DATE
);
## How to Run

Open project in Eclipse or IntelliJ

Start MySQL server

Update DB username/password in DatabaseConnection.java

Run:
Application.App

##Flow
AddMemberForm
→ LibraryService
→ MemberDAO
→ MySQL (members table)

IssueBookForm
→ LibraryService
→ BorrowDAO
→ MySQL (borrow_records table)

Project Status

Add Member ✅
Add Book ✅
Issue Book ✅
Return Book ✅
MySQL Connected ✅

