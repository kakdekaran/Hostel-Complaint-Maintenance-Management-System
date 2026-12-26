# Hostel Complaint & Maintenance Management System

## Problem Statement
Hostel students often face issues like electrical faults, plumbing leaks, or broken furniture, but tracking and resolving these issues is difficult using traditional paper registers. Wardens struggle to assign and monitor tasks, while maintenance staff have no central system to track their assigned work.

## Objectives
This project aims to build a role-based **Hostel Complaint & Maintenance Management System** where:
1. **Students** can report room-specific complaints and track their status.
2. **Wardens/Managers** can view all complaints and assign them to staff.
3. **Maintenance Staff** can view assigned tasks, log the work done (and cost), and mark complaints as resolved.

## Features
- **Role-Based Authentication**: Secure login for Students, Wardens, Maintenance Staff, and Admins.
- **Automated Workflows**: When a student reports a complaint, their ID and Room are automatically captured.
- **Role-Specific Dashboards**: Each user type sees a customized dashboard with statistics relevant to their role.
- **Maintenance Records**: Track the specific action taken, cost, and remarks for every resolved issue.

## Technology Stack
- **Frontend**: HTML5, CSS3, Bootstrap 5, Thymeleaf
- **Backend**: Java 17, Spring Boot 3.2, Spring Security
- **Database**: MySQL 8.0, Spring Data JPA (Hibernate)

## Database Tables
1. **users**: Stores all system users and their roles (STUDENT, WARDEN, MAINTENANCE_STAFF, ADMIN).
2. **rooms**: Stores hostel rooms, blocks, and capacities.
3. **complaints**: Stores issues reported by students, linked to their specific room.
4. **maintenance_records**: Stores the work history done by staff on a complaint.

## ER Diagram
Refer to `database/ER-Diagram.md` for the database schema relationships.

## How to Run
1. Create a MySQL database named `hostel_management`.
2. Update `application.properties` with your MySQL credentials.
3. Run the Spring Boot application using Maven: `mvn spring-boot:run`.
4. The database will automatically initialize and insert sample data.
5. Open your browser and navigate to `http://localhost:8080`.

## Demo Credentials
Use these pre-configured accounts to explore the role-based workflows:

| Role | Email | Password |
|------|-------|----------|
| **Student** | student@gmail.com | student123 |
| **Warden** | warden@gmail.com | warden123 |
| **Staff** | staff@gmail.com | staff123 |
| **Admin** | admin@gmail.com | admin123 |

## Demo Workflow
1. **Login as Student**: Submit a new complaint (e.g., "Fan not working"). Note that you don't need to select your name or room; the system knows who you are.
2. **Login as Warden**: Go to "All Complaints", find the new pending complaint, and assign it to "Ramesh Technician".
3. **Login as Staff**: Find the complaint under "Assigned to Me", click "Start Work", and then "Mark Resolved" to log the repair cost and actions taken.
4. **Login as Student**: Verify that your complaint status now shows as "RESOLVED".
