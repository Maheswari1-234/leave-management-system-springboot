package com.example.leavemanage.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leavemanage.models.Admin;



public interface Repository1 extends JpaRepository<Admin,Integer>{
	 Optional<Admin> findByUsername(String username);
	    boolean existsByUsername(String username);

}
