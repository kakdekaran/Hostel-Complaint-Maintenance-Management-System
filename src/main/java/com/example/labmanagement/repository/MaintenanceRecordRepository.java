package com.example.labmanagement.repository;

import com.example.labmanagement.entity.MaintenanceRecord;
import com.example.labmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord, Long> {
    List<MaintenanceRecord> findByStaff(User staff);
}
