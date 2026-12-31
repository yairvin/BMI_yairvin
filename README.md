# BMI Web Application

Java Servlet web application (Maven, Tomcat 9 / `javax.servlet`) for registration, login, BMI calculation, and viewing user-scoped BMI and weight averages, backed by an embedded H2 file database[cite: 15].

## Requirements

- Java 8+
- Maven
- Tomcat 9 (or run via SmartTomcat in IntelliJ IDEA)[cite: 15]

## Project Layout

```text
src/main/java/com/name/app/
├── AppInitListener.java          → creates users and bmi_results tables (with username) on startup
├── BmiCalculatorServlet.java     → GET /bmi (calculates BMI, classifies category, saves for current user)
├── BmiAverageServlet.java        → GET /bmi-average (average BMI for current user)
├── WeightAverageServlet.java     → GET /weight-average (average weight for current user)
├── LoginServlet.java             → GET/POST /login (authenticates user and stores username in session)
├── RegisterServlet.java          → GET/POST /register (creates new user in users table)
└── db/
    └── DatabaseManager.java      → H2 connection (jdbc:h2:~/myapp-db/data;AUTO_SERVER=TRUE)
