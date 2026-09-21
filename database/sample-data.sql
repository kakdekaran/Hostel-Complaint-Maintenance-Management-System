USE lab_management;

-- Insert Users
INSERT INTO users (name, email, phone, role) VALUES 
('Admin User', 'admin@college.edu', '9999999999', 'ADMIN'),
('Dr. Smith', 'smith@college.edu', '8888888888', 'FACULTY'),
('Alice Student', 'alice@student.college.edu', '7777777777', 'STUDENT'),
('Tech Rahul', 'rahul@college.edu', '6666666666', 'TECHNICIAN');

-- Insert Equipment
INSERT INTO equipment (equipment_code, name, category, lab_name, location, purchase_date, status) VALUES 
('PC-001', 'Desktop Computer', 'Computer', 'Computer Lab 1', 'Desk 1', '2023-01-15', 'WORKING'),
('PC-002', 'Desktop Computer', 'Computer', 'Computer Lab 1', 'Desk 2', '2023-01-15', 'WORKING'),
('PC-003', 'Desktop Computer', 'Computer', 'Computer Lab 1', 'Desk 3', '2023-01-15', 'DAMAGED'),
('OSC-001', 'Oscilloscope', 'Electronics', 'Electronics Lab', 'Bench A', '2022-05-20', 'WORKING'),
('DMM-001', 'Digital Multimeter', 'Electronics', 'Electronics Lab', 'Bench B', '2022-06-10', 'WORKING'),
('ARD-001', 'Arduino Kit', 'Microcontroller', 'IoT Lab', 'Shelf 1', '2024-02-01', 'WORKING'),
('RPI-001', 'Raspberry Pi', 'Microcontroller', 'IoT Lab', 'Shelf 2', '2024-02-05', 'UNDER_REPAIR'),
('PRT-001', 'Laser Printer', 'Peripherals', 'Computer Lab 1', 'Corner Desk', '2021-11-11', 'WORKING');

-- Insert Complaints
-- Note: Assuming IDs for Users (1=Admin, 2=Faculty, 3=Student, 4=Tech) 
-- and Equipment (3=PC-003, 7=RPI-001) based on the auto-increment order above.
INSERT INTO complaints (equipment_id, reported_by, title, description, priority, status, reported_date) VALUES 
(3, 3, 'PC not turning on', 'The computer on Desk 3 is completely dead. No power.', 'HIGH', 'IN_PROGRESS', '2026-09-18'),
(7, 2, 'Raspberry Pi overheating', 'The device gets very hot after 5 minutes of usage.', 'MEDIUM', 'PENDING', '2026-09-20'),
(8, 2, 'Printer paper jam', 'The printer is repeatedly jamming paper.', 'LOW', 'RESOLVED', '2026-09-10');

-- Update resolved date for the resolved complaint
UPDATE complaints SET resolved_date = '2026-09-11' WHERE id = 3;

-- Insert Maintenance Records
-- Note: Assuming Complaint ID 3 is the printer issue, Technician ID 4 is Rahul
INSERT INTO maintenance_records (complaint_id, technician_id, action_taken, maintenance_date, cost, remarks) VALUES 
(3, 4, 'Cleared paper jam and cleaned rollers', '2026-09-11', 0.0, 'Working fine now. Advised not to use thick paper.');
