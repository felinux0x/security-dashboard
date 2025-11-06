# Security Scan Results Dashboard

## Description

This project is a web application designed for security teams (Pentest, Red Team, Blue Team) to centralize and manage security scan results. It allows users to upload reports from various scanning tools, processes the data, and displays it on a unified dashboard. This facilitates the triage, management, and tracking of vulnerabilities.

## Core Features

- **User Authentication:** The application is secured with a robust login system based on Spring Security, ensuring that only authorized personnel can access the data.
- **Role-Based Access Control (RBAC):** Implements two distinct user roles:
  - `ROLE_ADMIN`: Can create projects and manage users.
  - `ROLE_ANALYST`: Can upload scan reports and view dashboards.
- **Project-Based Organization:** Allows for the creation of "Projects" to logically group different scans (e.g., "Q4 External Scan," "Client XYZ Application Scan").
- **Report Upload:** Analysts can upload security scan reports (e.g., Nmap XML) to a specific project.
- **Automated Parsing:** The backend includes parsers to read uploaded reports, extract key information (hosts, open ports, vulnerabilities), and persist it in the database.
- **Centralized Dashboard:** Provides a comprehensive dashboard for each project, showing:
  - A summary of discovered hosts.
  - A list of the most common open ports.
  - A detailed table of vulnerabilities (Host, Port, CVE, Severity).
- **Vulnerability Management:** Analysts can update the status of each vulnerability (e.g., "Corrected," "Accepted," "Pending") directly from the dashboard.

## Technologies Used

- **Backend:**
  - Java 17
  - Spring Boot 3
  - Spring Web
  - Spring Security
  - Spring Data JPA
- **Frontend:**
  - Thymeleaf
  - Bootstrap 5
- **Database:**
  - H2 In-Memory Database (for development and demonstration)
- **Build Tool:**
  - Apache Maven

## Prerequisites

- Java JDK 17 or later
- Apache Maven 3.9 or later

## How to Run the Application

1. **Clone the repository or download the source code.**

2. **Navigate to the project's root directory:**
   ```sh
   cd security-dashboard
   ```

3. **Build the project using Maven:**
   ```sh
   mvn clean install
   ```

4. **Run the application:**
   ```sh
   mvn spring-boot:run
   ```

5. **Access the application:**
   Open your web browser and go to `http://localhost:8080`.

## H2 In-Memory Database

For ease of development, this project is configured to use an H2 in-memory database. This means no external database setup is required, and all data will be reset when the application is stopped.

- **H2 Console URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** `password`

## Default Users

Two users are created by default when the application starts:

- **Administrator:**
  - **Username:** `admin`
  - **Password:** `adminpass`

- **Analyst:**
  - **Username:** `analyst`
  - **Password:** `analystpass`

## Project Structure

```
security-dashboard
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── securitydashboard
│   │   │               ├── config         # Spring Security configuration
│   │   │               ├── controller     # Spring MVC controllers
│   │   │               ├── domain         # JPA entity classes
│   │   │               ├── repository     # Spring Data JPA repositories
│   │   │               ├── service        # Business logic and services
│   │   │               ├── DataLoader.java  # Pre-populates the database
│   │   │               └── SecurityDashboardApplication.java # Main application class
│   │   └── resources
│   │       ├── static         # Static assets (CSS, JS, images)
│   │       ├── templates      # Thymeleaf HTML templates
│   │       └── application.properties # Application configuration
├── pom.xml                  # Maven project configuration
└── README.md                # This file
```
