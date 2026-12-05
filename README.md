 LaundryTrack: Laundry Management System
LaundryTrack is a desktop-based Laundry Management System built using Java Swing and Microsoft Access. It is designed to streamline laundry shop operations by providing a robust platform for managing customers, tracking orders, calculating sales dynamically, and generating detailed reports.

✨ Key Features
🔐 Role-Based Authentication: Secure login for Admins and Employees with strict password format validation.

👥 Customer Management (CRUD): Add, update, search, and delete customer records with built-in phone number validation.

📦 Dynamic Order Management: Create and update orders. The system dynamically calculates the Total (Kilo × Price) based on the selected service.

📊 Smart Reporting: An interactive dashboard for Admins featuring summary cards (Total Orders, Sales, Unpaid, Pending) and a filtered data table.

🖨️ Report Printing: Direct print capability for generated reports.

🔒 Username Change Limit: Admin usernames can only be changed up to 3 times. Every change is logged in a history table to ensure accountability.

🛠️ Technologies Used
Language: Java (JDK 21)

GUI Framework: Java Swing (Absolute Layout)

Database: Microsoft Access (.accdb)

JDBC Driver: UCanAccess 5.0.1

Date Picker Library: JCalendar 1.4

IDE: Apache NetBeans

🗄️ Database Architecture (Optimized & Normalized)
Unlike standard beginner projects, this database is normalized to 3NF to ensure data integrity and optimize performance.

No hardcoded text: Services, Statuses, and Payment types are stored in dedicated Lookup Tables (tblServices, tblStatus, tblPaymentStatus).

No redundant calculations: The Total column is intentionally removed from tblOrders. It is calculated dynamically using SQL JOIN operations (SUM(o.Kilo * s.PricePerKilo)) to prevent data inconsistencies if service prices change.

Database Tables:
tblUsers – User accounts and login credentials.

tblCustomers – Customer details.

tblOrders – Main transaction table (uses Foreign Keys for Services, Status, etc.).

tblServices – Lookup table for laundry services and price per kilo.

tblStatus – Lookup table for order statuses (Pending, Washing, Ready, Completed).

tblPaymentStatus – Lookup table for payment states (Unpaid, Partial, Paid).

tblUsernameHistory – Audit trail for Admin username changes.

🚀 Setup & Installation Guide
1. Database Setup (Crucial)
To prevent file-locking issues (especially if using OneDrive), do not store the database inside the project folder.

Create a folder at C:\LaundryDB\.

Place the LaundryTrack.accdb file inside that folder.

2. Open the Project in NetBeans
Open Apache NetBeans.

Go to File > Open Project and select the LAUNDRYSHOP folder.

3. Add the Required Libraries
Right-click on the Libraries folder in NetBeans and select Add JAR/Folder. Add the following JAR files (ensure they are placed in the project's lib folder):

ucanaccess-5.0.1.jar

jackcess-3.0.1.jar (or higher)

hsqldb-2.5.0.jar (or higher)

commons-lang3-3.12.0.jar

commons-logging-1.2.jar

jcalendar-1.4.jar

AbsoluteLayout-RELEASE260.jar

4. Configure the Database Path
Open DBConnection.java and ensure the absolute path matches your local setup:

java
private static final String DB_PATH = "C:/LaundryDB/LaundryTrack.accdb";
5. Build and Run
Right-click the LAUNDRYSHOP project and select Clean and Build.

Right-click LOGIN.java and select Run File.

🔑 Default Login Credentials
Role	Username	Password
Admin	admin	JR@9_01
Employee	emp1	CPL@1_01
(Note: Passwords follow the strict format: Initials@Month_Day
