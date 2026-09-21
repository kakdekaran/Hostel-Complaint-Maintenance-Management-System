package com.example.labmanagement.repository;

import com.example.labmanagement.entity.Complaint;
import com.example.labmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByStudent(User student);
    long countByStudentAndStatus(User student, String status);
    long countByStatus(String status);
}
