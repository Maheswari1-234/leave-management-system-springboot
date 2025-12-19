package com.example.leavemanage.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.leavemanage.models.Admin;
import com.example.leavemanage.models.Employee;
import com.example.leavemanage.repository.ERepository;
import com.example.leavemanage.repository.Repository1;



@Service
public class Servicerole {

    @Autowired
    private Repository1 adminRepo;
    @Autowired
    private ERepository employeeRepo;
    @Autowired
    private PasswordEncoder encoder;

    
    public String registerAdmin(Admin admin) {
        if (adminRepo.existsByUsername(admin.getUsername())) {
            return "Username already exists!";
        }
        admin.setPassword(encoder.encode(admin.getPassword()));
        adminRepo.save(admin);
        return "Admin registered successfully!";
    }

    public String registerEmployee(Employee emp) {
        if (employeeRepo.existsByUsername(emp.getUsername())) {
            return "Username already exists!";
        }
        emp.setPassword(encoder.encode(emp.getPassword()));
        employeeRepo.save(emp);
        return "Employee registered successfully!";
    }


    public Object login(String username, String password) {
        Optional<Admin> adminOpt = adminRepo.findByUsername(username);
        if (adminOpt.isPresent() && encoder.matches(password, adminOpt.get().getPassword())) {
            return "Admin login successful\nDetails: " + adminOpt.get();
        }

        Optional<Employee> empOpt = employeeRepo.findByUsername(username);
        if (empOpt.isPresent() && encoder.matches(password, empOpt.get().getPassword())) {
            return "Employee login successful\nDetails: " + empOpt.get();
        }

        return "Invalid username or password";
    }
}

