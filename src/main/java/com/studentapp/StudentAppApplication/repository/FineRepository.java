package com.studentapp.StudentAppApplication.repository;


import com.studentapp.StudentAppApplication.model.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface FineRepository extends JpaRepository<Fine, Long> {
    List<Fine> findByRollNumber(String rollNumber);
    
    List<Fine> findByRollNumberAndBranchAndYearAndSection(
        String rollNumber, String branch, int year, String section);
    
    @Query("SELECT SUM(f.amount) FROM Fine f WHERE f.rollNumber = :rollNumber AND f.paid = false")
    Double getTotalUnpaidFinesByRollNumber(@Param("rollNumber") String rollNumber);
}