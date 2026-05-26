package com.studentapp.StudentAppApplication.service;

// FineService.java

import com.studentapp.StudentAppApplication.model.Fine;
import com.studentapp.StudentAppApplication.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FineService {
    private final FineRepository fineRepository;
    
    @Autowired
    public FineService(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }
    
    public Fine addFine(Fine fine) {
        return fineRepository.save(fine);
    }
    
    public List<Fine> getFinesByStudent(String rollNumber, String branch, int year, String section) {
        return fineRepository.findByRollNumberAndBranchAndYearAndSection(rollNumber, branch, year, section);
    }
    
    public double getTotalUnpaidFines(String rollNumber) {
        Double total = fineRepository.getTotalUnpaidFinesByRollNumber(rollNumber);
        return total != null ? total : 0.0;
    }
    
    @Transactional
    public Fine updateFineAmount(Long fineId, double additionalAmount) {
        Fine fine = fineRepository.findById(fineId)
            .orElseThrow(() -> new RuntimeException("Fine not found"));
        
        fine.setAmount(fine.getAmount() + additionalAmount);
        return fineRepository.save(fine);
    }
    
    @Transactional
    public void markAsPaid(Long fineId) {
        Fine fine = fineRepository.findById(fineId)
            .orElseThrow(() -> new RuntimeException("Fine not found"));
        
        fine.setPaid(true);
        fineRepository.save(fine);
    }
}
