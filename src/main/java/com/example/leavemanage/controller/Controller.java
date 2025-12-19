package com.example.leavemanage.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.leavemanage.models.Admin;
import com.example.leavemanage.models.Employee;
import com.example.leavemanage.models.LeaveApplication;
import com.example.leavemanage.repository.ERepository;
import com.example.leavemanage.repository.LeaveRepository;
import com.example.leavemanage.repository.Repository1;
import com.example.leavemanage.services.Servicerole;

@RestController
@RequestMapping("/api")
public class Controller {
	@Autowired
	private ERepository employeeRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private Servicerole service;
	@Autowired
	private Repository1 adminRepo;
	@Autowired
	private LeaveRepository leaveRepo;
	private boolean isValidEmployee(String username, String password) {
	    Optional<Employee> empOpt = employeeRepo.findByUsername(username);
	    return empOpt.isPresent() && passwordEncoder.matches(password, empOpt.get().getPassword());
	}

	private boolean isValidAdmin(String username, String password) {
	    Optional<Admin> adminOpt = adminRepo.findByUsername(username);
	    return adminOpt.isPresent() && passwordEncoder.matches(password, adminOpt.get().getPassword());
	}

	@PostMapping("/register/admin")
	public ResponseEntity<String> registerAdmin(@RequestBody Admin admin) {
	    return ResponseEntity.ok(service.registerAdmin(admin));
	}

	@PostMapping("/register/employee")
	public ResponseEntity<String> registerEmployee(@RequestBody Employee emp) {
	    return ResponseEntity.ok(service.registerEmployee(emp));
	}

	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestParam String username, @RequestParam String password) {
	    Object result = service.login(username, password);
	    return ResponseEntity.ok(result);
	}


	

	@PostMapping("/apply")
	public ResponseEntity<String> applyLeave(@RequestBody LeaveApplication leave) {
	    if (!isValidEmployee(leave.getUsername(), leave.getPassword())) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username or password is incorrect");
	    }

	    leave.setStatus("PENDING");
	    leaveRepo.save(leave);
	    return ResponseEntity.ok("Leave applied successfully");
	}
	@PostMapping("/status")
	public ResponseEntity<?> checkLeaveStatus(@RequestBody LeaveApplication request) {
	    if (!isValidEmployee(request.getUsername(), request.getPassword())) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username or password is incorrect");
	    }

	    List<LeaveApplication> list = leaveRepo.findByUsername(request.getUsername());
	    return ResponseEntity.ok(list);
	}
	@GetMapping("/admin/all")
	public ResponseEntity<?> getAllLeaves(@RequestParam String username, @RequestParam String password) {
	    Optional<Admin> adminOpt = adminRepo.findByUsername(username);

	    if (adminOpt.isEmpty() || !passwordEncoder.matches(password, adminOpt.get().getPassword())) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
	    }

	    List<LeaveApplication> leaves = leaveRepo.findAll();
	    return ResponseEntity.ok(leaves);
	}

	@PutMapping("/admin/respond/{id}")
	public ResponseEntity<String> respondLeave(
	    @PathVariable Long id,
	    @RequestParam String status,
	    @RequestBody Admin admin
	) {
	    if (!isValidAdmin(admin.getUsername(), admin.getPassword())) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username or password is incorrect");
	    }

	    Optional<LeaveApplication> leaveOpt = leaveRepo.findById(id);
	    if (leaveOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Leave request not found");
	    }

	    LeaveApplication leave = leaveOpt.get();

	    if (status.equalsIgnoreCase("REJECTED")) {
	        leave.setStatus("REJECTED");
	        leaveRepo.delete(leave);
	        return ResponseEntity.ok("Leave rejected and deleted");
	    } else if (status.equalsIgnoreCase("ACCEPTED")) {
	        leave.setStatus("ACCEPTED");
	        leaveRepo.save(leave);
	        return ResponseEntity.ok("Leave accepted");
	    } else {
	        return ResponseEntity.badRequest().body("Invalid status");
	    }
	}



}
