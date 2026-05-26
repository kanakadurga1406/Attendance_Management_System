package com.studentapp.StudentAppApplication.security;

import com.studentapp.StudentAppApplication.model.Teacher;
import com.studentapp.StudentAppApplication.repository.TeacherRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;

@Component
public class TeacherJwtFilter extends OncePerRequestFilter {

    private final TeacherJwtUtil teacherJwtUtil;
    private final TeacherRepository teacherRepository;

    public static final String TEACHER_ATTRIBUTE = "teacher";

    public TeacherJwtFilter(TeacherJwtUtil teacherJwtUtil, TeacherRepository teacherRepository) {
        this.teacherJwtUtil = teacherJwtUtil;
        this.teacherRepository = teacherRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
            throws ServletException, IOException {

        // Skip filter for login and register endpoints
        if (request.getRequestURI().equals("/api/teacher/login") || 
            request.getRequestURI().equals("/api/teacher/register")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            Long teacherId = teacherJwtUtil.validateTeacherTokenAndGetId(token);
            if (teacherId != null) {
                Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
                if (teacher != null) {
                    request.setAttribute(TEACHER_ATTRIBUTE, teacher);
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(teacher, null, Collections.emptyList());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}