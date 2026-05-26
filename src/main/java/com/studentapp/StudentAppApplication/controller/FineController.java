package com.studentapp.StudentAppApplication.controller;

// FineController.java


import com.studentapp.StudentAppApplication.model.Fine;
import com.studentapp.StudentAppApplication.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {
    private final FineService fineService;
    
    @Autowired
    public FineController(FineService fineService) {
        this.fineService = fineService;
    }
    
    @PostMapping
    public ResponseEntity<Fine> addFine(@RequestBody Fine fine) {
        Fine savedFine = fineService.addFine(fine);
        return ResponseEntity.ok(savedFine);
    }
    
    @GetMapping("/student")
    public ResponseEntity<List<Fine>> getFinesByStudent(
        @RequestParam String rollNumber,
        @RequestParam String branch,
        @RequestParam int year,
        @RequestParam String section) {
        
        List<Fine> fines = fineService.getFinesByStudent(rollNumber, branch, year, section);
        return ResponseEntity.ok(fines);
    }
    
    @GetMapping("/student/total")
    public ResponseEntity<Double> getTotalUnpaidFines(@RequestParam String rollNumber) {
        double total = fineService.getTotalUnpaidFines(rollNumber);
        return ResponseEntity.ok(total);
    }
    
    @PatchMapping("/{fineId}/add")
    public ResponseEntity<Fine> addToExistingFine(
        @PathVariable Long fineId,
        @RequestParam double amount) {
        
        Fine updatedFine = fineService.updateFineAmount(fineId, amount);
        return ResponseEntity.ok(updatedFine);
    }
    
    @PatchMapping("/{fineId}/pay")
    public ResponseEntity<Void> markFineAsPaid(@PathVariable Long fineId) {
        fineService.markAsPaid(fineId);
        return ResponseEntity.ok().build();
    }
}