# ER Diagram - Hostel Complaint Management System

```mermaid
erDiagram
    ROOMS ||--o{ USERS : "houses (students)"
    ROOMS ||--o{ COMPLAINTS : "has"
    USERS ||--o{ COMPLAINTS : "reports (student)"
    USERS ||--o{ MAINTENANCE_RECORDS : "performs (staff)"
    COMPLAINTS ||--o{ MAINTENANCE_RECORDS : "resolved via"

    USERS {
        Long id PK
        String name
        String email
        String password
        String phone
        String role "STUDENT, WARDEN, MAINTENANCE_STAFF, ADMIN"
        Long room_id FK "Nullable for staff"
    }

    ROOMS {
        Long id PK
        String roomNumber
        String block
        int floor
        int capacity
    }

    COMPLAINTS {
        Long id PK
        Long student_id FK
        Long room_id FK
        String category "ELECTRICAL, PLUMBING, etc."
        String title
        String description
        String priority
        String status "PENDING, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED"
        Date created_at
        Date resolved_at
    }

    MAINTENANCE_RECORDS {
        Long id PK
        Long complaint_id FK
        Long staff_id FK
        String action_taken
        Double cost
        String remarks
        Date maintenance_date
    }
```
