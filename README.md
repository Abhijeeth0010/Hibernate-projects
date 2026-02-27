# 🎯 StudentCRUD-Hibernate

This project demonstrates how to perform **CRUD (Create, Read, Update, Delete)** operations on a **Student** entity using **Hibernate ORM (JPA implementation)** in a Java application.

Hibernate simplifies database interaction by mapping Java objects to relational database tables, letting you focus on logic instead of SQL queries.

---

## 🧠 What You’ll Learn

This example shows how to:

✔ Configure Hibernate for database access  
✔ Map a Java class (`Student`) to a database table  
✔ Create (save) student records  
✔ Read (fetch) student records  
✔ Update existing students  
✔ Delete student records  
✔ Use `Session`, `Transaction`, and Hibernate APIs

These are the core steps for building real-world apps that persist data in a database using object-relational mapping.

---

## 🛠️ Tech Stack

| Category | Technology |
|----------|------------|
| **Language** | Java |
| **ORM** | Hibernate (JPA) |
| **Database** | MySQL / PostgreSQL / any SQL DB |
| **Build Tool** | Maven |

---

🚀 Setup & Run
📌 Prerequisites

JDK 11+

Maven

A running SQL database (e.g., MySQL) with connection info updated

🏃 Run Locally

Clone the repository:

git clone https://github.com/Abhijeeth0010/StudentCRUD-Hibernate.git
cd StudentCRUD-Hibernate

Update the database config:

Open:

src/main/resources/hibernate.cfg.xml

And set your:

database URL

username

password

dialect (MySQL/PostgreSQL/etc.)

Build & Run:

mvn clean install
mvn exec:java

This will execute the CRUD logic (create, read, update, and delete operations) on the Student table.

🧠 CRUD Explained

Here’s a quick overview of how each operation works:

✅ Create

Creates a new student object and saves it in the database using session.save()

📖 Read

Fetches students by ID or displays all saved records via session.get() and queries

✏️ Update

Retrieves a student, modifies fields, and calls session.update() to persist changes

❌ Delete

Finds a student by ID and removes it using session.delete()

By using Session + Transaction, Hibernate ensures data integrity and manages SQL transactions under the hood.
