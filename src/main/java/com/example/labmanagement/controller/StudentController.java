package com.example.labmanagement.controller;

import com.example.labmanagement.entity.Complaint;
import com.example.labmanagement.entity.User;
import com.example.labmanagement.repository.ComplaintRepository;
import com.example.labmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    private User getLoggedInStudent(Principal principal) {
        return userRepository.findByEmail(principal.getName()).orElse(null);
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        User student = getLoggedInStudent(principal);
        
        long pending = complaintRepository.countByStudentAndStatus(student, "PENDING");
        long inProgress = complaintRepository.countByStudentAndStatus(student, "IN_PROGRESS");
        long resolved = complaintRepository.countByStudentAndStatus(student, "RESOLVED");
        long myComplaints = pending + inProgress + resolved + complaintRepository.countByStudentAndStatus(student, "CLOSED");
        
        model.addAttribute("myComplaints", myComplaints);
        model.addAttribute("pending", pending);
        model.addAttribute("inProgress", inProgress);
        model.addAttribute("resolved", resolved);
        model.addAttribute("student", student);
        
        return "student/dashboard";
    }

    @GetMapping("/complaints")
    public String myComplaints(Model model, Principal principal) {
        User student = getLoggedInStudent(principal);
        model.addAttribute("complaints", complaintRepository.findByStudent(student));
        return "student/complaints";
    }

    @GetMapping("/complaints/add")
    public String showAddComplaintForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "student/complaint_form";
    }

    @PostMapping("/complaints/add")
    public String submitComplaint(@ModelAttribute Complaint complaint, Principal principal) {
        User student = getLoggedInStudent(principal);
        complaint.setStudent(student);
        complaint.setRoom(student.getRoom());
        complaint.setStatus("PENDING");
        complaintRepository.save(complaint);
        return "redirect:/student/complaints";
    }
}
