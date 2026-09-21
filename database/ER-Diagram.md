# Hostel Complaint Management System - Detailed ER Diagram

Below is the detailed Entity-Relationship (ER) diagram representing the database schema based on the JPA entities of the application. 

> [!TIP]
> The diagram below is generated using Mermaid. It visually represents the tables, their attributes, and the relationships between them. 

```mermaid
erDiagram
    users {
        Long id PK
        String name
        String email
        String password
        String phone
        String role "STUDENT, WARDEN, MAINTENANCE_STAFF, ADMIN"
        String rollNo "Student only"
        String registrationNumber "Student only"
        String studyYear "Student only"
        String branch "Student only"
        String gender "Student only"
        String bloodGroup "Student only"
        String guardianName "Student only"
        String guardianPhone "Student only"
        Long room_id FK "Student only"
    }

    rooms {
        Long id PK
        String roomNumber
        String block
        int floor
        int capacity
    }

    complaints {
        Long id PK
        Long student_id FK
        Long room_id FK
        String category "ELECTRICAL, PLUMBING, CLEANLINESS, etc."
        String title
        String description
        String priority "LOW, MEDIUM, HIGH"
        String status "PENDING, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED"
        LocalDate created_at
        LocalDate resolved_at
    }

    maintenance_records {
        Long id PK
        Long complaint_id FK
        Long staff_id FK
        String action_taken
        Double cost
        String remarks
        LocalDate maintenance_date
    }

    %% Relationships
    users }o--|| rooms : "resides in (if student)"
    complaints }o--|| users : "reported by (student)"
    complaints }o--|| rooms : "associated with"
    maintenance_records }o--|| complaints : "resolves"
    maintenance_records }o--|| users : "performed by (staff)"

```

### Table Breakdown

1. **`users` Table**: Stores all types of users in the system (`STUDENT`, `WARDEN`, `MAINTENANCE_STAFF`, `ADMIN`). It includes extended profile fields specifically for students (like `rollNo`, `branch`, `bloodGroup`, etc.) and a foreign key to the `rooms` table for room assignment.
2. **`rooms` Table**: Contains information about the hostel rooms, including `roomNumber`, `block`, `floor`, and `capacity`.
3. **`complaints` Table**: Logs the complaints made by students. It links back to the `users` table (`student_id`) and the `rooms` table (`room_id`). It tracks the `status`, `category`, and `priority` of the complaint.
4. **`maintenance_records` Table**: Logs the maintenance actions taken on a complaint. It links back to the `complaints` table (`complaint_id`) and the `users` table (`staff_id` - the maintenance staff who performed the work), storing the `action_taken`, `cost`, and `remarks`.
