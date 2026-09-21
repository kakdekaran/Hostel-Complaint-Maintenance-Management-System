package com.example.labmanagement.controller;

import com.example.labmanagement.entity.Complaint;
import com.example.labmanagement.entity.MaintenanceRecord;
import com.example.labmanagement.entity.User;
import com.example.labmanagement.repository.ComplaintRepository;
import com.example.labmanagement.repository.MaintenanceRecordRepository;
import com.example.labmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private MaintenanceRecordRepository maintenanceRecordRepository;

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private com.example.labmanagement.repository.RoomRepository roomRepository;

    private User getLoggedInStaff(Principal principal) {
        return userRepository.findByEmail(principal.getName()).orElse(null);
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        User staff = getLoggedInStaff(principal);
        
        List<MaintenanceRecord> assignments = maintenanceRecordRepository.findByStaff(staff);
        List<Complaint> assignedComplaints = assignments.stream()
            .map(MaintenanceRecord::getComplaint)
            .distinct()
            .collect(Collectors.toList());

        long inProgress = assignedComplaints.stream().filter(c -> c.getStatus().equals("IN_PROGRESS")).count();
        long resolved = assignedComplaints.stream().filter(c -> c.getStatus().equals("RESOLVED")).count();

        model.addAttribute("assignedToMe", assignedComplaints.size());
        model.addAttribute("inProgress", inProgress);
        model.addAttribute("resolved", resolved);
        model.addAttribute("assignedComplaints", assignedComplaints);
        
        return "staff/dashboard";
    }

    @PostMapping("/complaints/start/{id}")
    public String startWork(@PathVariable Long id) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        complaint.setStatus("IN_PROGRESS");
        complaintRepository.save(complaint);
        return "redirect:/staff/dashboard";
    }

    @GetMapping("/complaints/resolve/{id}")
    public String showResolveForm(@PathVariable Long id, Model model) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        model.addAttribute("complaint", complaint);
        return "staff/resolve_form";
    }

    @PostMapping("/complaints/resolve/{id}")
    public String markResolved(@PathVariable Long id, 
                               @RequestParam String actionTaken, 
                               @RequestParam Double cost, 
                               @RequestParam String remarks, 
                               Principal principal) {
        User staff = getLoggedInStaff(principal);
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        
        // Update complaint
        complaint.setStatus("RESOLVED");
        complaint.setResolvedAt(LocalDate.now());
        complaintRepository.save(complaint);
        
        // Find existing record and update it, or create a new one
        List<MaintenanceRecord> records = maintenanceRecordRepository.findByStaff(staff);
        MaintenanceRecord record = records.stream()
            .filter(r -> r.getComplaint().getId().equals(complaint.getId()))
            .findFirst()
            .orElse(new MaintenanceRecord());
            
        record.setComplaint(complaint);
        record.setStaff(staff);
        record.setActionTaken(actionTaken);
        record.setCost(cost);
        record.setRemarks(remarks);
        record.setMaintenanceDate(LocalDate.now());
        maintenanceRecordRepository.save(record);
        
        return "redirect:/staff/dashboard";
    }

    @GetMapping("/students/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("rooms", roomRepository.findAll());
        return "staff/student_form";
    }

    @PostMapping("/students/add")
    public String addStudent(@org.springframework.web.bind.annotation.ModelAttribute User user, @org.springframework.web.bind.annotation.RequestParam Long roomId) {
        com.example.labmanagement.entity.Room room = roomRepository.findById(roomId).orElse(null);
        if (room != null) {
            long currentOccupancy = userRepository.countByRoom(room);
            if (currentOccupancy >= room.getCapacity()) {
                return "redirect:/staff/students/add?error=RoomCapacityReached";
            }
        }
        user.setRole("STUDENT");
        user.setRoom(room);
        userRepository.save(user);
        return "redirect:/staff/dashboard";
    }
}
