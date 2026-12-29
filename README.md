# BMI Web Application

A Maven-based Java servlet web app (Tomcat 9 / `javax.servlet`) for BMI calculation, user authentication, and viewing BMI and weight averages, backed by an embedded H2 file database.

---

## Requirements

- Java 8
- Maven
- Tomcat 9 (deploy the built WAR to `webapps/`, or run via `mvn tomcat7:run`)

---

## Project layout

```text
src/main/java/com/name/app/
├── AppInitListener.java          → startup hook, creates DB tables & seeds initial BMI rows if empty
├── BmiCalculatorServlet.java     → BMI calculation and saving results
├── BmiAverageServlet.java        → GET /bmi-average
├── WeightAverageServlet.java     → GET /weight-average
├── db/
│   └── DatabaseManager.java      → opens H2 connections
└── auth/
    ├── LoginServlet.java         → GET/POST /login
    └── LogoutServlet.java        → GET /logout

src/main/webapp/
└── WEB-INF/
    └── web.xml                   → servlet / H2 console configuration
