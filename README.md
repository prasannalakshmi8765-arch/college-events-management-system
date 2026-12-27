# College Events & Activities Management System

A web-based application developed to manage college events and activities efficiently. It provides separate access for students, organizers, and administrators.

## Features

- User login and registration
- Role-based access for Students, Organizers, and Admins
- Create and manage college events
- Browse events by category
- Student event registration
- View registered events
- Admin dashboard
- Organizer dashboard
- Student dashboard

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming |
| Spring Boot | Application framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Thymeleaf | Frontend templates |
| HTML, CSS, JavaScript | User interface |
| MySQL | Database |
| Maven | Dependency management |

## Project Structure

```text
college-events/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/collegeevents/
│   │   └── resources/
│   │       ├── templates/
│   │       ├── static/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Database Setup

1. Install MySQL.
2. Create a database:

```sql
CREATE DATABASE college_events;
```

3. Configure your database connection using environment variables or a local configuration file.

## Run the Application

1. Clone the repository:

```bash
git clone https://github.com/prasanna lakshmi/college-events-management-system.git
```

2. Open the project in Eclipse or another Java IDE.
3. Configure your MySQL database connection.
4. Run `CollegeEventsApplication.java`.
5. Open your browser:

```text
http://localhost:8083
```

## Event Categories

- Technical
- Cultural
- Academic

## Project Objective

To simplify college event management by providing a centralized platform for event creation, student participation, and administrative management.

## Developer

Developed as a Java Spring Boot academic project.