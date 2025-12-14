**FIND YOUR BED - PG Management System 🏠**
FIND YOUR BED is a Java-based application designed to streamline the management of Paying Guest (PG) accommodations.
It replaces manual record-keeping with an automated system to track room availability, manage student bookings, and prevent data errors like double-booking.
Features
Admin Dashboard: View real-time list of available beds and room prices.
Student Booking: seamless booking interface for new tenants.
Smart Validation: Prevents "Double Booking" by checking live status before confirming.
Data Persistence: Stores all tenant and room data securely in a MySQL database.
Error Handling: Robust handling of database connection failures and invalid inputs.

** Tech Stack**
Language: Java (Core)
Database: MySQL
Connectivity: JDBC (Java Database Connectivity)
IDE: Eclipse / VS Code

 **Prerequisites**
Before running this project, ensure you have the following installed:
Java Development Kit (JDK 8 or higher)
MySQL Server & Workbench
MySQL Connector/J (JDBC Driver)

**Database Setup**
You must create the database before running the code. Open MySQL Workbench and run the following SQL script:
SQL
CREATE DATABASE find_your_bed_db;
USE find_your_bed_db;

-- 1. Create Beds Table
CREATE TABLE beds (
    bed_id INT PRIMARY KEY,
    room_number INT,
    price DOUBLE,
    status VARCHAR(20) DEFAULT 'AVAILABLE'
);

-- 2. Create Bookings Table
CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(50),
    bed_id INT,
    booking_date DATE
);

-- 3. Insert Dummy Data
INSERT INTO beds (bed_id, room_number, price, status) VALUES 
(101, 1, 5000, 'AVAILABLE'),
(102, 1, 5000, 'AVAILABLE'),
(201, 2, 6000, 'AVAILABLE');

**Installation & Setup**
Clone the Repository
Bash
git clone https://github.com/YourUsername/FindYourBed_Project.git
Import to Eclipse
Open Eclipse -> File -> Open Projects from File System -> Select the project folder.
Configure Database
Open src/Java_project/DBConnection.java.
Update the USER and PASSWORD fields with your MySQL credentials.
Add Dependencies
Right-click Project -> Build Path -> Add External Archives.
Select the mysql-connector-j-x.x.x.jar file.

**How to Run**
Navigate to src/Java_project/AdminPanel.java.
Right-click and select Run As > Java Application.
Follow the on-screen instructions in the Console.

 **Future Enhancements**
Rent Calculation Logic: Implement dynamic rent calculation based on joining date (Pro-rata basis).
GUI: Upgrade from Console to a Swing/JavaFX Interface.
Reports: Generate monthly payment reports for the admin.

Created by 
Guntaka Durga Rakesh Reddy
