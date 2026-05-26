package com.studentapp.StudentAppApplication.security;

import com.studentapp.StudentAppApplication.model.Hod;
import com.studentapp.StudentAppApplication.repository.HodRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final HodRepository hodRepository;

    public static final String HOD_ATTRIBUTE = "hod";

    public JwtFilter(JwtUtil jwtUtil, HodRepository hodRepository) {
        this.jwtUtil = jwtUtil;
        this.hodRepository = hodRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            Long hodId = jwtUtil.validateTokenAndGetUserId(token);
            if (hodId != null) {
                Hod hod = hodRepository.findById(hodId).orElse(null);
                if (hod != null) {
                    request.setAttribute(HOD_ATTRIBUTE, hod);
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(hod, null, Collections.emptyList());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
