package com.studentapp.StudentAppApplication.security;

import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class TeacherJwtUtil {
    private final String SECRET = "TeacherSpecificSecretKey123forSatyakarthik12345678hodregistrationforlakshmikantha";
    private final long EXPIRATION_TIME = 86400000; // 24 hours

    public String generateTeacherToken(Long teacherId) {
        return Jwts.builder()
                .setSubject("TEACHER_" + teacherId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public Long validateTeacherTokenAndGetId(String token) {
        try {
            Claims claims = Jwts.parser()
                              .setSigningKey(SECRET)
                              .parseClaimsJws(token)
                              .getBody();
            
            String subject = claims.getSubject();
            if (subject != null && subject.startsWith("TEACHER_")) {
                return Long.parseLong(subject.substring(8));
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}