# Hospital Management System

A **Java-based Hospital Management System** with a **Swing GUI** that allows managing patients, doctors, appointments, and billing efficiently. This project demonstrates object-oriented programming, GUI design, and basic data management in Java.

---

## Features

### 1. Patient Management
- Add, update, delete, and search patients.
- Fields: **Name, Age, Disease**.
- Real-time updates in the GUI table.

### 2. Doctor Management
- Add, update, delete, and search doctors.
- Fields: **Name, Specialization**.
- Real-time updates in the GUI table.

### 3. Appointment Management
- Schedule appointments by selecting **Patient** and **Doctor** from dropdowns.
- Enter **Date** (YYYY-MM-DD) for appointments.
- View all appointments in a table.

### 4. Billing System
- Generate bills for patients.
- Select patient from a dropdown.
- Enter the **amount**.
- View all bills in a table.

### 5. User-Friendly GUI
- Built with **Java Swing**.
- Tabbed interface for easy navigation: **Patients, Doctors, Appointments, Billing**.
- Dynamic dropdowns update automatically when patients or doctors are added/updated/deleted.

---

## Technologies Used
- Java (JDK 24)
- Java Swing for GUI
- Object-Oriented Programming (OOP) principles
- No external database (data is stored in memory for simplicity)

---

## Project Structure

HospitalManagement/
│
├── src/
│ ├── HospitalGUI.java 

│ ├── Hospital.java 

│ ├── Patient.java 

│ ├── Doctor.java 

│ ├── Appointment.java 

│ └── Bill.java 

└── README.md 



---

## How to Run

1. **Clone the repository**
```bash
git clone https://github.com/sanskaar2186/Hospital-Management-System.git
```

2.Navigate to the project folder
```commandline
   cd HospitalManagement/src

```
3.Compile all Java files
```commandline
javac *.java

```
4.Run the GUI
```commandline
java main

```

# Future Improvements

Integrate a database (MySQL/SQLite) to store data permanently.

Add login/authentication for admins and staff.

Add report generation (daily, weekly, monthly).

Enhance appointment notifications with email/SMS.

# License

This project is open-source and free to use.