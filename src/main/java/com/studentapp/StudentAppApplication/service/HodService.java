package com.studentapp.StudentAppApplication.service;

import com.studentapp.StudentAppApplication.dto.*;
import com.studentapp.StudentAppApplication.model.Hod;
import com.studentapp.StudentAppApplication.repository.HodRepository;
import com.studentapp.StudentAppApplication.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HodService {

    private final HodRepository hodRepo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder;

    public HodService(HodRepository hodRepo, JwtUtil jwtUtil) {
        this.hodRepo = hodRepo;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Hod registerHod(HodDTO dto) {
        Hod hod = new Hod();
        hod.setName(dto.getName());
        hod.setEmail(dto.getEmail());
        hod.setPassword(passwordEncoder.encode(dto.getPassword()));
        hod.setDepartment(dto.getDepartment());
        return hodRepo.save(hod);
    }

    public AuthResponse login(LoginDTO loginDTO) {
        Optional<Hod> optionalHod = hodRepo.findByEmail(loginDTO.getEmail());
        if (optionalHod.isPresent()) {
            Hod hod = optionalHod.get();
            if (passwordEncoder.matches(loginDTO.getPassword(), hod.getPassword())) {
                String token = jwtUtil.generateToken(hod.getId());
                return new AuthResponse(token, hod.getId());
            }
        }
        throw new RuntimeException("Invalid email or password");
    }
}
