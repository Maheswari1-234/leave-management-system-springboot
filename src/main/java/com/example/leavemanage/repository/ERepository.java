package com.example.leavemanage.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leavemanage.models.Employee;



public interface ERepository extends JpaRepository<Employee,Integer>{
	 Optional<Employee> findByUsername(String username);
	    boolean existsByUsername(String username);
}

