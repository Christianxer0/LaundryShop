Here is a comprehensive and professional `README.md` for your project. You can copy and paste this into a file named **`README.md`** in your project folder or GitHub repository. It is structured to impress your panelists during your defense.

***

# 🧺 LaundryTrack: Laundry Management System

**LaundryTrack** is a desktop-based Laundry Management System built using **Java Swing** and **Microsoft Access**. It is designed to streamline laundry shop operations by providing a robust platform for managing customers, tracking orders, calculating sales dynamically, and generating detailed reports.

---

## ✨ Key Features

*   **🔐 Role-Based Authentication:** Secure login for **Admins** and **Employees** with strict password format validation.
*   **👥 Customer Management (CRUD):** Add, update, search, and delete customer records with built-in phone number validation.
*   **📦 Dynamic Order Management:** Create and update orders. The system dynamically calculates the `Total` (Kilo × Price) based on the selected service.
*   **📊 Smart Reporting:** An interactive dashboard for Admins featuring summary cards (Total Orders, Sales, Unpaid, Pending) and a filtered data table.
*   **🖨️ Report Printing:** Direct print capability for generated reports.
*   **🔒 Username Change Limit:** Admin usernames can only be changed up to **3 times**. Every change is logged in a history table to ensure accountability.

---

## 🛠️ Technologies Used

*   **Language:** Java (JDK 21)
*   **GUI Framework:** Java Swing (Absolute Layout)
*   **Database:** Microsoft Access (`.accdb`)
*   **JDBC Driver:** UCanAccess 5.0.1
*   **Date Picker Library:** JCalendar 1.4
*   **IDE:** Apache NetBeans

---

## 🗄️ Database Architecture (Optimized & Normalized)

Unlike standard beginner projects, this database is **normalized to 3NF** to ensure data integrity and optimize performance.
*   **No hardcoded text:** Services, Statuses, and Payment types are stored in dedicated Lookup Tables (`tblServices`, `tblStatus`, `tblPaymentStatus`).
*   **No redundant calculations:** The `Total` column is intentionally removed from `tblOrders`. It is calculated dynamically using SQL `JOIN` operations (`SUM(o.Kilo * s.PricePerKilo)`) to prevent data inconsistencies if service prices change.

### Database Tables:
1.  `tblUsers` – User accounts and login credentials.
2.  `tblCustomers` – Customer details.
3.  `tblOrders` – Main transaction table (uses Foreign Keys for Services, Status, etc.).
4.  `tblServices` – Lookup table for laundry services and price per kilo.
5.  `tblStatus` – Lookup table for order statuses (Pending, Washing, Ready, Completed).
6.  `tblPaymentStatus` – Lookup table for payment states (Unpaid, Partial, Paid).
7.  `tblUsernameHistory` – Audit trail for Admin username changes.

---

## 🚀 Setup & Installation Guide

### 1. Database Setup (Crucial)
To prevent file-locking issues (especially if using OneDrive), **do not store the database inside the project folder**.
1. Create a folder at `C:\LaundryDB\`.
2. Place the `LaundryTrack.accdb` file inside that folder.

### 2. Open the Project in NetBeans
1. Open Apache NetBeans.
2. Go to **File > Open Project** and select the `LAUNDRYSHOP` folder.

### 3. Add the Required Libraries
Right-click on the **Libraries** folder in NetBeans and select **Add JAR/Folder**. Add the following JAR files (ensure they are placed in the project's `lib` folder):
*   `ucanaccess-5.0.1.jar`
*   `jackcess-3.0.1.jar` (or higher)
*   `hsqldb-2.5.0.jar` (or higher)
*   `commons-lang3-3.12.0.jar`
*   `commons-logging-1.2.jar`
*   `jcalendar-1.4.jar`
*   `AbsoluteLayout-RELEASE260.jar`

### 4. Configure the Database Path
Open `DBConnection.java` and ensure the absolute path matches your local setup:
```java
private static final String DB_PATH = "C:/LaundryDB/LaundryTrack.accdb";
```

### 5. Build and Run
1. Right-click the `LAUNDRYSHOP` project and select **Clean and Build**.
2. Right-click `LOGIN.java` and select **Run File**.

---

## 🔑 Default Login Credentials

| Role | Username | Password |
| :--- | :--- | :--- |
| **Admin** | `admin` | `JR@9_01` |
| **Employee** | `emp1` | `CPL@1_01` |

*(Note: Passwords follow the strict format: `Initials@Month_Day`)*

---

## 🛡️ Security & Defense Highlights

If asked during a project defense, here are the key technical highlights of this system:
1.  **SQL Injection Prevention:** All database transactions use `PreparedStatement` with parameterized queries (`?`), preventing malicious SQL injections.
2.  **Resource Management:** Database connections and ResultSets are handled using Java's `try-with-resources` blocks, ensuring connections are closed automatically to prevent memory leaks and database locks.
3.  **Data Integrity:** The system enforces strict Referential Integrity in MS Access. Customers with existing orders cannot be deleted, and passwords are validated using Regular Expressions (Regex).

---

## 🐛 Troubleshooting

*   **Error: `connection does not exist` or `given file does not exist`**
    *   **Fix:** Make sure MS Access is completely closed. Ensure the path in `DBConnection.java` points exactly to `C:/LaundryDB/LaundryTrack.accdb`. Do not put the database in a OneDrive synced folder.
*   **Error: `Source resource does not exist` during Build**
    *   **Fix:** Open `nbproject/project.xml` and ensure there are no `<libraries>` tags pointing to old/deleted paths. Delete the `build` folder and rebuild.
