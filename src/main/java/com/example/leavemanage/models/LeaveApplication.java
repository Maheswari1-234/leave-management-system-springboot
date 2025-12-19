package com.example.leavemanage.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class LeaveApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;  // Provided by employee
    private String reason;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status = "PENDING";  // Default value

    @Transient  // Not saved to DB, just used for verifying login
    private String password;

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // --- toString (optional) ---

    @Override
    public String toString() {
        return "LeaveApplication{" +
               "id=" + id +
               ", username='" + username + '\'' +
               ", reason='" + reason + '\'' +
               ", fromDate=" + fromDate +
               ", toDate=" + toDate +
               ", status='" + status + '\'' +
               '}';
    }
}
