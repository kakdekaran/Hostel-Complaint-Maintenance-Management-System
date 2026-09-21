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

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/manager")
public class ManagerController {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MaintenanceRecordRepository maintenanceRecordRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long totalComplaints = complaintRepository.count();
        long pending = complaintRepository.countByStatus("PENDING");
        long assigned = complaintRepository.countByStatus("ASSIGNED");
        long inProgress = complaintRepository.countByStatus("IN_PROGRESS");
        long resolved = complaintRepository.countByStatus("RESOLVED");

        model.addAttribute("totalComplaints", totalComplaints);
        model.addAttribute("pending", pending);
        model.addAttribute("assigned", assigned);
        model.addAttribute("inProgress", inProgress);
        model.addAttribute("resolved", resolved);
        
        return "manager/dashboard";
    }

    @GetMapping("/complaints")
    public String allComplaints(Model model) {
        model.addAttribute("complaints", complaintRepository.findAll());
        return "manager/complaints";
    }

    @GetMapping("/complaints/assign/{id}")
    public String showAssignForm(@PathVariable Long id, Model model) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        List<User> staffs = userRepository.findAll().stream()
                .filter(u -> u.getRole().equals("MAINTENANCE_STAFF"))
                .collect(Collectors.toList());

        model.addAttribute("complaint", complaint);
        model.addAttribute("staffs", staffs);
        return "manager/assign_form";
    }

    @PostMapping("/complaints/assign/{id}")
    public String assignComplaint(@PathVariable Long id, @RequestParam Long staffId) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        User staff = userRepository.findById(staffId).orElseThrow();
        
        complaint.setStatus("ASSIGNED");
        complaintRepository.save(complaint);
        
        // Create an initial maintenance record to represent the assignment
        MaintenanceRecord record = new MaintenanceRecord();
        record.setComplaint(complaint);
        record.setStaff(staff);
        record.setActionTaken("Assigned to " + staff.getName()); // temporary value
        maintenanceRecordRepository.save(record);
        
        return "redirect:/manager/complaints";
    }
}
