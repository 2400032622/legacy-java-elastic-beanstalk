# Elastic Beanstalk Deployment of a Legacy Java Application

**Project Title:** Elastic Beanstalk Deployment of a Legacy Java Application  
**Project ID:** `24CC3014-P037`  
**Team ID:** `Y24-SAA-Team178`  
**Target Platform:** AWS Elastic Beanstalk (Apache Tomcat on 64-bit Amazon Linux)  
**Architecture:** Classic Java EE MVC (Servlets + JSP + JSTL + DAO)  

---

## 1. Project Overview

This project is a real, fully-functional **University Course & Student Enrollment Portal** engineered to demonstrate the migration and deployment of a traditional "legacy-style" Java Enterprise (`.war`) web application to **AWS Elastic Beanstalk**.

### Why "Legacy Java"?
In modern cloud engineering, "legacy Java" refers to monolithic, server-rendered applications built on Java EE web specifications (`HttpServlet`, `JSP`, `JSTL`, `web.xml`) deployed into servlet containers like **Apache Tomcat**, rather than modern containerized microservices.

### Key Capabilities & Features:
- **Course Catalog & Search:** Search and filter academic courses by keyword or department with live seat indicators.
- **Student Management:** Register students, validate duplicate IDs/emails, view enrolled course loads, and manage profiles.
- **Course Enrollment Engine:** Enrolls students with real-time seat availability validation and duplicate enrollment prevention.
- **Class Rosters & Schedules:** Inspect roster by course or schedule by student.
- **Academic Dashboard & Telemetry:** Aggregates department metrics, popular courses, and server telemetry (JVM memory, uptime, OS).
- **AWS Health Check Endpoint (`/health`):** Dedicated JSON endpoint for Elastic Beanstalk Application Load Balancers (ALB) and CloudWatch alarms.
- **Zero Database Setup Needed:** Features a thread-safe in-memory data store with realistic seed data, running out-of-the-box.

---

## 2. System Architecture

The application implements a clean 3-tier **Model-View-Controller (MVC)** architecture:

```
+---------------------------------------------------------------+
|                      Web Browser / Client                     |
+---------------------------------------------------------------+
                               |
                               | HTTP Requests (Port 80 / 443)
                               v
+---------------------------------------------------------------+
|             AWS Elastic Beanstalk / Load Balancer             |
|                  Health check probe: /health                  |
+---------------------------------------------------------------+
                               |
                               v
+---------------------------------------------------------------+
|               Apache Tomcat Servlet Container                 |
|                                                               |
|  [web.xml Deployment Descriptor & Routing]                    |
|                                                               |
|  +---------------------------------------------------------+  |
|  | Controller Layer (Java Servlets)                        |  |
|  | - HomeServlet, CourseServlet, StudentServlet            |  |
|  | - EnrollmentServlet, DashboardServlet, HealthServlet    |  |
|  +---------------------------------------------------------+  |
|                               |                               |
|                               v                               |
|  +---------------------------------------------------------+  |
|  | Service & Business Logic Layer                          |  |
|  | - EnrollmentService (Validation, Capacity, Rules)       |  |
|  +---------------------------------------------------------+  |
|                               |                               |
|                               v                               |
|  +---------------------------------------------------------+  |
|  | Data Access Object (DAO) Layer                          |  |
|  | - CourseDAO, StudentDAO, EnrollmentDAO                  |  |
|  +---------------------------------------------------------+  |
|                               |                               |
|                               v                               |
|  +---------------------------------------------------------+  |
|  | Data Layer (Thread-Safe InMemoryDatabase Store)         |  |
|  | - ConcurrentHashMap / Atomic Sequence Generators        |  |
|  +---------------------------------------------------------+  |
|                               |                               |
|                               v (Model Forwarding)            |
|  +---------------------------------------------------------+  |
|  | Presentation View Layer (JSP + JSTL + Bootstrap 5)      |  |
|  | - home.jsp, courses.jsp, students.jsp, enroll.jsp       |  |
|  | - roster.jsp, dashboard.jsp, 404.jsp, 500.jsp           |  |
|  +---------------------------------------------------------+  |
+---------------------------------------------------------------+
```

---

## 3. Project Structure

```
legacy-java-elastic-beanstalk/
├── .ebextensions/
│   └── 01_tomcat.config          # AWS Elastic Beanstalk runtime & ALB health check configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/university/enrollment/
│   │   │       ├── model/        # Entities: Course, Student, Enrollment
│   │   │       ├── dao/          # Data Access: CourseDAO, StudentDAO, EnrollmentDAO, InMemoryDatabase
│   │   │       ├── service/      # Business Logic: EnrollmentService
│   │   │       └── controller/   # Servlets: HomeServlet, CourseServlet, StudentServlet,
│   │   │                         #           EnrollmentServlet, DashboardServlet, HealthServlet
│   │   ├── resources/            # Application resources
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── web.xml       # Servlet 3.1+ deployment descriptor
│   │       │   └── views/        # Server-rendered JSP templates (MVC Views)
│   │       │       ├── common/   # Reusable header and footer fragments
│   │       │       ├── home.jsp
│   │       │       ├── courses.jsp
│   │       │       ├── course-detail.jsp
│   │       │       ├── students.jsp
│   │       │       ├── enroll.jsp
│   │       │       ├── roster.jsp
│   │       │       ├── dashboard.jsp
│   │       │       ├── 404.jsp
│   │       │       └── 500.jsp
│   │       ├── static/           # Static web assets
│   │       │   ├── css/style.css
│   │       │   └── js/main.js
│   │       └── index.jsp         # Root redirect to /home
│   └── test/
│       └── java/                 # Automated JUnit 5 test suite
│           └── com/university/enrollment/
│               ├── service/EnrollmentServiceTest.java
│               └── dao/CourseDAOTest.java & StudentDAOTest.java
├── pom.xml                       # Maven build configuration (Produces ROOT.war)
├── .gitignore                    # Git ignore rules for Java/Maven
└── README.md                     # Project documentation & deployment guide
```

---

## 4. Prerequisites

To build and run this project locally, ensure you have:
- **Java Development Kit (JDK):** Version 11, 17, or 21 LTS (`java -version`)
- **Apache Maven:** Version 3.6+ (`mvn -version`)
- **Git:** Version 2.x+ (`git --version`)

---

## 5. Local Execution & Testing

### A. Run Automated Unit & Integration Tests
Execute all test suites with Maven:
```bash
mvn clean test
```

### B. Run the Application Locally
Run the lightweight embedded server with a single Maven command:
```bash
mvn jetty:run
```
Once started, open your web browser and navigate to:
**`http://localhost:8080`**

### C. Build the Production WAR Bundle
To compile and package the web application archive for AWS deployment:
```bash
mvn clean package
```
This generates the deployable artifact at:
**`target/ROOT.war`**

> **Note:** Naming the artifact `ROOT.war` ensures that AWS Elastic Beanstalk automatically mounts the application at the root context path (`http://<environment-domain>/`), eliminating the need for sub-paths like `/legacy-java/`.

---

## 6. AWS Elastic Beanstalk Deployment Guide

### Option 1: Deployment via AWS Management Console (Recommended for beginners)

1. **Sign in to the AWS Console** and navigate to the **Elastic Beanstalk** service.
2. Click **Create Application**.
3. **Configure Environment:**
   - **Application Name:** `legacy-java-university-portal`
   - **Environment Name:** `legacyjava-env`
   - **Platform:** Select **Tomcat**
   - **Platform Branch:** `Tomcat 9 on 64-bit Amazon Linux 2` or `Tomcat 10.1 on 64-bit Amazon Linux 2023`
4. **Application Code:**
   - Select **Upload your code**
   - **Version Label:** `v1.0.0`
   - Click **Choose file** and upload `target/ROOT.war` (or the zip bundle containing `ROOT.war` + `.ebextensions/`).
5. **Configure More Options (Presets):**
   - Under **Processes / Health Check**, verify the Health Check path is set to: `/health`
   - Under **Environment Properties**, you can optionally supply:
     - `PROJECT_ID` = `24CC3014-P037`
     - `TEAM_ID` = `Y24-SAA-Team178`
6. Click **Submit / Create Environment**.
7. AWS will provision the EC2 instance, security group, load balancer, and Tomcat container. Within 3–5 minutes, your environment health will turn **Green (Ok)**.
8. Click the environment URL (e.g. `http://legacyjava-env.eba-xxxx.us-east-1.elasticbeanstalk.com`) to launch the application.

---

### Option 2: Deployment via AWS Elastic Beanstalk CLI (EB CLI)

If you have the `eb` CLI installed:
```bash
# 1. Initialize Elastic Beanstalk
eb init -p "Tomcat 9 on 64-bit Amazon Linux 2" legacy-java-app --region us-east-1

# 2. Create the environment and deploy
eb create legacy-java-env

# 3. Deploy updates
eb deploy

# 4. Open the deployed application in browser
eb open
```

---

## 7. AWS Health Check & Telemetry API (`/health`)

AWS Elastic Beanstalk periodically queries the `/health` endpoint. When the application is running normally, it responds with `HTTP 200 OK` and a JSON diagnostic payload:

```json
{
  "status": "UP",
  "service": "Legacy Java University Portal",
  "projectId": "24CC3014-P037",
  "teamId": "Y24-SAA-Team178",
  "targetPlatform": "AWS Elastic Beanstalk (Apache Tomcat)",
  "timestamp": "2026-08-31T14:15:00.000Z",
  "uptimeSeconds": 1420,
  "applicationData": {
    "coursesLoaded": 8,
    "studentsRegistered": 6,
    "activeEnrollments": 10
  },
  "jvmMetrics": {
    "javaVersion": "21.0.9",
    "usedMemoryMB": 64,
    "totalMemoryMB": 256,
    "maxMemoryMB": 512
  }
}
```

---

## 8. University Viva / Presentation Q&A

| Question | Answer Summary |
| :--- | :--- |
| **Why is this considered a Legacy Java application?** | It uses the traditional Java EE web architecture (Servlets, JSP, JSTL, and `web.xml`) packaged into a `.war` file for deployment to a servlet container (Apache Tomcat), rather than containerized microservices or Spring Boot embedded jars. |
| **Why is the WAR named `ROOT.war`?** | In Apache Tomcat, `ROOT.war` is automatically deployed as the default root application (`/`), meaning users do not need to append a context path to the URL. |
| **What role does `.ebextensions` play?** | It allows configuration-as-code for AWS Elastic Beanstalk, defining JVM heap memory settings, custom environment variables, and the ALB health check path. |
| **How does the Health Check work on AWS?** | The Application Load Balancer sends periodic HTTP GET requests to `/health`. An HTTP 200 response signals to AWS that the EC2 instance and Tomcat container are healthy. |
| **How is concurrency handled without an external DB?** | `InMemoryDatabase` utilizes `ConcurrentHashMap` and `AtomicLong` counters to ensure thread-safe operations across concurrent HTTP requests. |

---

## 9. Verification & Test Summary

- [x] **Unit & Integration Tests:** 100% Passing (Testing enrollment rules, capacity checks, duplicate prevention, cascade deletion, and DAO queries).
- [x] **Build Lifecycle:** Maven cleanly compiles and packages `target/ROOT.war`.
- [x] **Endpoints Verified:** `/home`, `/courses`, `/course-detail`, `/students`, `/enroll`, `/roster`, `/dashboard`, `/health`.
