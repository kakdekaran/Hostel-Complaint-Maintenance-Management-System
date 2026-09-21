package com.example.labmanagement.controller;

import com.example.labmanagement.repository.RoomRepository;
import com.example.labmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private com.example.labmanagement.repository.ComplaintRepository complaintRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("userCount", userRepository.count());
        model.addAttribute("roomCount", roomRepository.count());
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String users(@org.springframework.web.bind.annotation.RequestParam(required = false) String role, Model model) {
        if (role != null && !role.isEmpty()) {
            model.addAttribute("users", userRepository.findByRole(role));
        } else {
            model.addAttribute("users", userRepository.findAll());
        }
        model.addAttribute("selectedRole", role);
        return "admin/users";
    }

    @GetMapping("/rooms")
    public String rooms(Model model) {
        model.addAttribute("rooms", roomRepository.findAll());
        return "admin/rooms";
    }

    @GetMapping("/complaints")
    public String complaints(Model model) {
        model.addAttribute("complaints", complaintRepository.findAll());
        return "admin/complaints";
    }

    @GetMapping("/staff/add")
    public String showAddStaffForm(Model model) {
        model.addAttribute("user", new com.example.labmanagement.entity.User());
        return "admin/staff_form";
    }

    @PostMapping("/staff/add")
    public String addStaff(@org.springframework.web.bind.annotation.ModelAttribute com.example.labmanagement.entity.User user) {
        user.setRole("MAINTENANCE_STAFF");
        userRepository.save(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/students/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("user", new com.example.labmanagement.entity.User());
        model.addAttribute("rooms", roomRepository.findAll());
        return "admin/student_form";
    }

    @PostMapping("/students/add")
    public String addStudent(@org.springframework.web.bind.annotation.ModelAttribute com.example.labmanagement.entity.User user, @org.springframework.web.bind.annotation.RequestParam Long roomId) {
        com.example.labmanagement.entity.Room room = roomRepository.findById(roomId).orElse(null);
        if (room != null) {
            long currentOccupancy = userRepository.countByRoom(room);
            if (currentOccupancy >= room.getCapacity()) {
                return "redirect:/admin/students/add?error=RoomCapacityReached";
            }
        }
        user.setRole("STUDENT");
        user.setRoom(room);
        userRepository.save(user);
        return "redirect:/admin/users";
    }
}
