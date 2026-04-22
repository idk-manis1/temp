# 📋 CLI Task Manager — Java + MySQL + Docker

> A complete, production-style CLI Task Manager built with **pure Java**, **JDBC**, and **MySQL**, fully containerized with **Docker & Docker Compose**.

---

## 🏗️ Project Structure

```
ToDoList/
├── src/
│   ├── model/
│   │   └── Task.java              ← Entity class (maps to DB table)
│   ├── repository/
│   │   └── TaskRepository.java    ← Raw SQL / JDBC (DAO layer)
│   ├── service/
│   │   └── TaskService.java       ← Business logic + validation
│   ├── util/
│   │   └── DBConnection.java      ← Singleton JDBC connection
│   └── main/
│       └── Main.java              ← CLI entry point & menu loop
├── sql/
│   └── schema.sql                 ← CREATE TABLE + seed data
├── lib/
│   └── mysql-connector-j-8.3.0.jar ← JDBC driver (you must add this)
├── Dockerfile                     ← Multi-stage build
├── docker-compose.yml             ← MySQL + App services
└── README.md
```

---

## ⚡ Quick Start

### Step 1 — Download the MySQL JDBC Driver

```bash
# Create the lib directory and download the driver
mkdir lib
curl -L https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar \
     -o lib/mysql-connector-j-8.3.0.jar
```

Or download manually from:  
🔗 https://dev.mysql.com/downloads/connector/j/ → Platform Independent → ZIP → extract the JAR

### Step 2 — Build & Run with Docker Compose

```bash
docker-compose up --build
```

That's it! Docker will:
1. Pull MySQL 8 image and initialize `taskdb` with your schema
2. Build the Java app (compile → package JAR → run)
3. Wait for MySQL to be healthy before starting the CLI

### Step 3 — Interact with the CLI

The terminal will drop into the interactive menu. Use number keys to navigate.

---

## 🔌 How Everything Connects

```
User
  │
  │  types menu choices
  ▼
Main.java  (CLI Layer)
  │  reads input, calls service methods
  ▼
TaskService.java  (Business Logic Layer)
  │  validates input, enforces rules
  ▼
TaskRepository.java  (Data Access Layer / DAO)
  │  builds PreparedStatements, executes SQL
  ▼
DBConnection.java  (Singleton JDBC Connection)
  │  JDBC URL: jdbc:mysql://mysql:3306/taskdb
  ▼
MySQL Docker Service  (mysql container)
  │  stores data in named volume: mysql_data
  ▼
Disk (persisted across restarts)
```

Each layer has **one responsibility** — this is the Layered Architecture / Separation of Concerns principle.

---

## ✅ Features

| Feature | Description |
|---|---|
| ➕ Add Task | Title, description, status, priority, optional due date |
| 📋 View All | Nicely formatted table of all tasks |
| ✏️ Update Task | Update any field selectively; blank = keep current |
| 🗑️ Delete Task | Confirm before permanent deletion |
| 🔍 Search | Keyword search across title and description |
| 🔎 Filter | Show only Pending or Completed tasks |

---

## 🛢️ Database Schema

```sql
CREATE TABLE tasks (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description TEXT,
    status      VARCHAR(20) NOT NULL DEFAULT 'Pending',
    priority    VARCHAR(20) NOT NULL DEFAULT 'Medium',
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    due_date    DATE
);
```

---

## 🐳 Docker Details

| Service | Image | Port |
|---|---|---|
| `mysql` | mysql:8.0 | 3307 (host) → 3306 (container) |
| `app` | openjdk:17-slim | — (CLI) |

- MySQL data is persisted in the `mysql_data` Docker volume
- The `app` service waits for MySQL health check before starting
- `stdin_open: true` + `tty: true` enable the interactive CLI

---

## 🛑 Stop & Clean Up

```bash
# Stop containers
docker-compose down

# Stop AND remove volume (deletes all task data)
docker-compose down -v
```

---

## 📚 Tech Stack

- **Java 17** — Core language
- **JDBC** — Direct database access (no ORM)
- **MySQL 8** — Relational database
- **Docker & Docker Compose** — Containerization
- **Layered Architecture** — model / repository / service / util / main
