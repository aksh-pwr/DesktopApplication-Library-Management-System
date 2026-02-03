## LIBRARY MANAGEMENT SYSTEM
Desktop Application using Core Java

Capstone / Internship Project

Developed by: <Your Name>
Technology: Java, Swing, JDBC, MySQL

## TECHNOLOGIES USED
Programming Language: Java (Core Java)
GUI Framework: Swing
Database: MySQL
Database Connectivity: JDBC
IDE Used: Eclipse / IntelliJ

## SYSTEM ARCHITECTURE
UI Layer (Swing Forms)
↓
Service Layer (Business Logic)
↓
DAO Layer (Database Operations)
↓
MySQL Database

## PROJECT MODULES
• Member Management
• Book Management
• Issue Book
• Return Book
• Database Connectivity
• Error Handling


## DATABASE DESIGN
Database Name: library_db

Tables Used:
• members
• books
• borrow_records

## MEMBERS TABLE
Table Name: members

Columns:
• id (Primary Key)
• name
• email
• phone

## BOOKS TABLE
Table Name: books

Columns:
• id (Primary Key)
• isbn
• title
• author
• quantity
• available

## BORROW RECORDS TABLE
Table Name: borrow_records

Columns:
• id (Primary Key)
• book_id
• member_id
• issue_date
• due_date

## ADD MEMBER MODULE
User enters member details:
• Name
• Email
• Phone

System validates data and stores it in the database.

## ISSUE BOOK MODULE
User enters:
• Book ID
• Member ID

System:
• Issues the book
• Sets issue date as current date
• Sets due date after 14 days

## RETURN BOOK MODULE
User returns a book by providing:
• Book ID
• Member ID

System updates:
• Book availability
• Borrow records

## ERROR HANDLING
• Empty input validation
• Database connection errors
• Invalid ID handling
• SQL exception handling


## OUTPUT SCREEN
• Main dashboard window
• Add Member form
• Issue Book form
• Return Book form
• Success / Error messages







