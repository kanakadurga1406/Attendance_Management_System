package com.studentapp.StudentAppApplication.repository;

import com.studentapp.StudentAppApplication.model.Hod;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HodRepository extends JpaRepository<Hod, Long> {
    Optional<Hod> findByEmail(String email);
}
