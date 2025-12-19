package com.example.leavemanage.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leavemanage.models.LeaveApplication;


public interface LeaveRepository extends JpaRepository<LeaveApplication, Long> {
    
    // Fetch all leaves by employee username
    List<LeaveApplication> findByUsername(String username);
}

