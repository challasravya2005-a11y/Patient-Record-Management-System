# Patient Record Management System

A beginner-friendly **console-based** project using Java, JDBC and MySQL.

## Features
- Add a patient
- View all patients
- Search for a patient by ID
- Delete a patient by ID

## Technologies
- Java
- MySQL
- JDBC (Java Database Connectivity)

## Database setup
1. Install and start MySQL.
2. Open MySQL Workbench or a MySQL terminal.
3. Run the script in `database/schema.sql`.

## Configure database connection
Open `src/DBConnection.java` and update:
- `USER` with your MySQL username (often `root`)
- `PASSWORD` with your own MySQL password

The default database name is `patient_management`.

## Add the MySQL JDBC driver
This project needs the MySQL Connector/J driver.
- In Eclipse: right-click the project → Build Path → Configure Build Path → Libraries → Add External JARs → select the MySQL Connector/J JAR.
- In IntelliJ IDEA: File → Project Structure → Modules → Dependencies → + → JARs or Directories → select the JAR.

## Run
Run `src/Main.java` from your IDE after setting up the database and JDBC driver.

## Project status
Beginner learning project. Build and test each feature before describing it as completed.
