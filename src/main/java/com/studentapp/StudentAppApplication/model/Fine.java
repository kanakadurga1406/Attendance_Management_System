package com.studentapp.StudentAppApplication.model;



// import jakarta.persistence.*;
// Fine.java


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String rollNumber;
    private String branch;
    private int year;
    private String section;
    private double amount;
    private LocalDateTime issuedDate;
    private boolean paid;
    
    // Constructors
    public Fine() {
        this.issuedDate = LocalDateTime.now();
        this.paid = false;
    }
    
    public Fine(String rollNumber, String branch, int year, String section, double amount) {
        this();
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.year = year;
        this.section = section;
        this.amount = amount;

    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getRollNumber() {
        return rollNumber;
    }
    
    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }
    
    public String getBranch() {
        return branch;
    }
    
    public void setBranch(String branch) {
        this.branch = branch;
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public String getSection() {
        return section;
    }
    
    public void setSection(String section) {
        this.section = section;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public LocalDateTime getIssuedDate() {
        return issuedDate;
    }
    
    public void setIssuedDate(LocalDateTime issuedDate) {
        this.issuedDate = issuedDate;
    }
    
    public boolean isPaid() {
        return paid;
    }
    
    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}