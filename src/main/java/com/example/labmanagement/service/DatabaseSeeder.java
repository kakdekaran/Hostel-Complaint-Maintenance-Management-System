package com.example.labmanagement.service;

import com.example.labmanagement.entity.Room;
import com.example.labmanagement.entity.User;
import com.example.labmanagement.repository.RoomRepository;
import com.example.labmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public void run(String... args) throws Exception {
        
        if (roomRepository.count() == 0) {
            String[] blocks = {"A", "B", "C", "D"};
            for (String block : blocks) {
                for (int floor = 1; floor <= 5; floor++) {
                    for (int roomNum = 1; roomNum <= 10; roomNum++) {
                        String roomNumber = block + "-" + floor + String.format("%02d", roomNum);
                        int capacity = (roomNum % 2 == 0) ? 2 : 4; // mix of 2 and 4 capacity
                        roomRepository.save(new Room(roomNumber, block, floor, capacity));
                    }
                }
            }
        }
        
        if (userRepository.count() == 0) {
            java.util.List<Room> allRooms = roomRepository.findAll();
            Room room = allRooms.get(0);
            
            User student = new User();
            student.setName("Student Name");
            student.setEmail("student@gmail.com");
            student.setPassword("student123");
            student.setPhone("9876543210");
            student.setRole("STUDENT");
            
            // Add Extended Profile Details
            student.setRollNo("CS24-105");
            student.setRegistrationNumber("REG-2024-9988");
            student.setStudyYear("Second Year");
            student.setBranch("Computer Science");
            student.setGender("Male");
            student.setBloodGroup("O+");
            student.setGuardianName("John Doe Sr.");
            student.setGuardianPhone("9988776655");
            
            // Find an appropriate room (Capacity > Occupancy)
            Room assignedRoom = null;
            for (Room r : allRooms) {
                if (userRepository.countByRoom(r) < r.getCapacity()) {
                    assignedRoom = r;
                    break;
                }
            }
            student.setRoom(assignedRoom);
            userRepository.save(student);

            User warden = new User();
            warden.setName("Mr. Sharma");
            warden.setEmail("warden@gmail.com");
            warden.setPassword("warden123");
            warden.setPhone("9988776655");
            warden.setRole("WARDEN");
            userRepository.save(warden);

            User staff = new User();
            staff.setName("Ramesh Technician");
            staff.setEmail("staff@gmail.com");
            staff.setPassword("staff123");
            staff.setPhone("8877665544");
            staff.setRole("MAINTENANCE_STAFF");
            userRepository.save(staff);

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword("admin123");
            admin.setPhone("7766554433");
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }
    }
}
