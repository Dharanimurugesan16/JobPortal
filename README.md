# Job Searching Portal

A web-based Job Searching Portal that connects job seekers with employers through a centralized platform. It allows employers to post and manage job opportunities while enabling job seekers to explore openings, manage their profiles, and track applications.

## Features

### Job Seekers
- Register and log in securely.
- Browse available job opportunities.
- View job details.
- Apply for suitable positions.
- Manage personal profiles.
- Track job applications.

### Employers
- Register and log in securely.
- Create and manage job postings.
- View job applications.
- Manage recruitment-related information.

### Security
- JWT-based authentication.
- Role-based access control for job seekers and employers.
- Secure access to application features.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend development |
| REST APIs | Client-server communication |
| MySQL | Database management |
| JWT | Authentication and authorization |
| Git & GitHub | Version control |

## System Architecture

The application follows a client-server architecture:

1. The frontend communicates with the backend through REST APIs.
2. Spring Boot handles business logic and API requests.
3. MySQL stores user, job, and application information.
4. JWT manages authenticated access to protected endpoints.

## Getting Started

### Prerequisites
- Java JDK
- Maven
- MySQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Dharanimurugesan16/JobPortal.git
cd JobPortal
```

### 2. Configure the Database

Create a MySQL database and update your Spring Boot `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database credentials with your local MySQL details.

### 3. Run the Application

```bash
mvn spring-boot:run
```

The backend will start on the configured Spring Boot port.

## Key Highlights

- Implemented REST APIs using Spring Boot.
- Integrated MySQL for persistent data storage.
- Implemented JWT-based authentication.
- Applied role-based authorization for different user types.
- Developed job posting and application management functionality.

## Learning Outcomes

- Backend development using Java and Spring Boot.
- Designing and integrating RESTful APIs.
- Database integration using MySQL.
- Implementing authentication and authorization.
- Understanding full-stack application architecture.

## Author

**Dharani M**

- GitHub: [Dharanimurugesan16](https://github.com/Dharanimurugesan16)
- LinkedIn: [Dharani Murugesan](https://www.linkedin.com/in/dharani-murugesan-b71a79290/)
