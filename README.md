# User Management System

A simple **Java-based User Management System** that allows users to register, log in, and manage their profiles.  
The project includes console color customization for better user experience and is connected to a database for persistent storage.

---

## 🚀 Features
- User Registration with validation  
- Secure Login system (with password handling)  
- View and update user profile after login  
- Console output with colors for better readability  
- Database integration for storing user details  
- Exception handling and input validation  

---

## 🛠️ Technologies Used
- **Java** (Core Java, OOP concepts)  
- **JDBC** (Java Database Connectivity)  
- **MySQL** (Database)  
- **Eclipse IDE** (for development)  
- **Console Colors** (for styled terminal output)  

---

Structure:
usermanagement/
├── main/ # Main application entry point
├── userservice/ # Business logic for user operations
├── database/ # Database connection & queries
├── model/ # User entity classes
├── utils/ # Helper classes (console colors, validation, etc.)
└── README.md # Project documentation


---

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/<your-username>/usermanagement.git

2. Open in IDE

Open the project in Eclipse (or any Java IDE).

3. Configure Database

Create a MySQL database, for example:
CREATE DATABASE userdb;

Create a user table:
CREATE TABLE users (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(100),
  fullname VARCHAR(100)
);

Update your DB connection file with your MySQL username & password.

4. Run the Application

Run the Main.java file.

Use console menu to Register, Login, and Manage Profile.

🎨 Console Colors

This project uses ANSI escape codes to display colored text in the console.
Example:

✅ Success → Green

⚠️ Warning → Yellow

❌ Error → Red

ℹ️ Info → Blue

📸 Sample Output
===========================
   USER MANAGEMENT SYSTEM
===========================
1. Register
2. Login
3. Exit
Enter your choice: 

📌 Future Enhancements

Password encryption (e.g., using BCrypt)

Role-based access (Admin / User)

GUI version (JavaFX or Swing)

REST API version (Spring Boot)


