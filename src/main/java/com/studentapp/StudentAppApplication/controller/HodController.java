package com.studentapp.StudentAppApplication.controller;

import com.studentapp.StudentAppApplication.model.Hod;
import com.studentapp.StudentAppApplication.repository.HodRepository;
import com.studentapp.StudentAppApplication.security.JwtFilter;
import com.studentapp.StudentAppApplication.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Optional;

@RestController
@RequestMapping("/api/hod")
public class HodController {

    @Autowired
    private HodRepository hodRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Hod hod) {
        if (hodRepository.findByEmail(hod.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        hod.setPassword(passwordEncoder.encode(hod.getPassword()));
        hodRepository.save(hod);
        return ResponseEntity.ok("HOD registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Hod loginData) {
        Optional<Hod> optionalHod = hodRepository.findByEmail(loginData.getEmail());
        if (optionalHod.isPresent()) {
            Hod hod = optionalHod.get();
            if (passwordEncoder.matches(loginData.getPassword(), hod.getPassword())) {
                String token = jwtUtil.generateToken(hod.getId());
                return ResponseEntity.ok(token);
            }
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @GetMapping("/me")
    public ResponseEntity<?> getLoggedInHod(HttpServletRequest request) {
        Hod hod = (Hod) request.getAttribute(JwtFilter.HOD_ATTRIBUTE);
        if (hod == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        hod.setPassword(null); // Hide password
        return ResponseEntity.ok(hod);
    }
}
