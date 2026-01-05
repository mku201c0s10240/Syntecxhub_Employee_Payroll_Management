# Syntecxhub_Employee_Payroll_Management
A console-based Employee Payroll Management System developed using **Java (JDBC)** and **MySQL**.  
This project performs employee salary calculations and stores data securely in a database.


# Features
1. Add new employee details
2. Automatic salary calculation:
  - HRA (House Rent Allowance)
  - DA (Dearness Allowance)
  - Tax
  - Net Salary
3. Generate employee payslip
4. Update employee salary
5. Display all employees
6. JDBC transaction management (commit & rollback)
7. Secure database operations using PreparedStatement


# Technologies Used
1. Java
2. JDBC
3. MySQL
4. SQL
5. Object-Oriented Programming (OOP)

# Salary Calculation Logic
HRA = 20% of Basic Salary

DA = 10% of Basic Salary

Tax = 5% of Basic Salary

Net Salary = Basic Salary + HRA + DA - Tax


# Sample Output
----- PAYSLIP -----

1. Employee ID   : 101
2. Employee Name : Raj
3. Basic Salary  : 25000
4. HRA           : 5000
5. DA            : 2500
6. Tax           : 1250
7. Net Salary    : 31250

# Acknowledgement
Thanks to Syntecxhub for guidance and internship support.

# Author
Nagaraj A

Java Developer | Backend Learner

# Database Structure


```sql
Employee Table

CREATE TABLE employee (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    designation VARCHAR(100),
    department VARCHAR(100),
    basic_salary DOUBLE
);

Payroll Table

CREATE TABLE payroll (
    payroll_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    hra DOUBLE,
    da DOUBLE,
    tax DOUBLE,
    net_salary DOUBLE,
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);
