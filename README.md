
# 🦁 Zoo Management System (Java + SQLite)

A Java desktop application to manage zoo operations such as species, animals, zookeepers, feeding schedules, medical records, births, and visitor tickets.

---

## 📌 Features
- Manage zoo species and animals
- Assign and track zookeepers
- Feeding schedule management
- Medical and birth record keeping
- Visitor ticket booking and reports
- SQL views & sample queries

---

## 🛠️ Tech Stack
- **Java** (JDK 8+)
- **SQLite** database
- **JDBC** for database connectivity  
- SQLite JDBC Driver: `sqlite-jdbc-3.42.0.0.jar`

---

## 📂 Project Structure
```

ZooManagement/
│
├─ src/                # Java source code
├─ schema/             # Table creation SQL scripts
├─ views/              # Database views
├─ queries/            # Sample SQL queries
├─ lib/                # SQLite JDBC driver JAR
├─ sample\_data.sql     # Initial data for testing
├─ build.bat           # Compile helper
├─ run.bat             # Run helper
└─ README.md

````

---

## ⚙️ Database Setup
Make sure **SQLite** is installed and accessible from the terminal.  
Run the following commands in the project root to create and populate the database:

```bash
sqlite3 zoo_management.db ".read schema/01_species.sql"
sqlite3 zoo_management.db ".read schema/02_animals.sql"
sqlite3 zoo_management.db ".read schema/03_zookeepers.sql"
sqlite3 zoo_management.db ".read schema/04_feeding_schedule.sql"
sqlite3 zoo_management.db ".read schema/05_medical_records.sql"
sqlite3 zoo_management.db ".read schema/06_birth_records.sql"
sqlite3 zoo_management.db ".read schema/07_visitor_tickets.sql"
sqlite3 zoo_management.db ".read sample_data.sql"
````

---

## ▶️ Build & Run

### **Windows (Recommended)**

**Compile the project:**

```bash
build.bat
```

**Run the project:**

```bash
run.bat
```

---

### **Manual Method**

If you don’t want to use `.bat` files:

```bash
javac -cp ".;lib/sqlite-jdbc-3.42.0.0.jar" -d out src\*.java
java -cp ".;lib/sqlite-jdbc-3.42.0.0.jar;out" MainMenu
```

---

## 📜 License

This project is released under the **MIT License**.
You are free to use, modify, and distribute this project with attribution.

---

```

---