# BMI Web Application

A Maven-based Java Servlet web application (Tomcat 9 / `javax.servlet`) for user registration, login, BMI calculation, and viewing BMI and weight averages, backed by an embedded H2 file database.

---

## Requirements

- Java 8+
- Maven
- Tomcat 9 (deploy the built WAR to `webapps/`, or run from your IDE)

---

## Project Layout

```text
src/main/java/com/name/app/
├── AppInitListener.java          → startup listener; creates H2 tables and seeds initial BMI rows
├── BmiCalculatorServlet.java     → GET /bmi (calculates BMI, classifies category, saves to DB)
├── BmiAverageServlet.java        → GET /bmi-average (average BMI across saved records)
├── WeightAverageServlet.java     → GET /weight-average (average weight across saved records)
├── LoginServlet.java             → GET/POST /login (authenticates against users, sets session)
├── RegisterServlet.java          → GET/POST /register (inserts new user into users)
└── db/
    └── DatabaseManager.java      → opens H2 connections (jdbc:h2:~/myapp-db/data;AUTO_SERVER=TRUE)
