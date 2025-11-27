package com.esd.filter;

import com.esd.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private static final String ID_TOKEN_COOKIE_NAME = "id_token";
    private static final String BEARER_PREFIX = "Bearer ";
    
    @Autowired
    private TokenService tokenService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                   FilterChain filterChain) throws ServletException, IOException {
        
        if (isPublicEndpoint(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }
        
        if (authenticateRequest(request, response, filterChain)) {
            return;
        }
        
        sendUnauthorizedResponse(response, "Authentication required. Please login again.");
    }
    
    private boolean isPublicEndpoint(String path) {
        return path.startsWith("/api/oauth") || 
               path.startsWith("/oauth2") ||
               path.startsWith("/login") ||
               path.startsWith("/swagger-ui") || 
               path.startsWith("/v3/api-docs") ||
               path.startsWith("/error");
    }
    
    private boolean authenticateRequest(HttpServletRequest request, HttpServletResponse response, 
                                       FilterChain filterChain) throws IOException, ServletException {
        String idToken = extractIdToken(request);
        
        if (idToken != null && validateAndSetAuthentication(idToken, request, response, filterChain)) {
            return true;
        }
        
        return authenticateViaSession(request, response, filterChain);
    }
    
    private boolean validateAndSetAuthentication(String idToken, HttpServletRequest request, 
                                                 HttpServletResponse response, FilterChain filterChain) 
            throws IOException, ServletException {
        try {
            Map<String, Object> tokenInfo = tokenService.validateIdToken(idToken);
            
            if (isTokenExpired(tokenInfo)) {
                sendUnauthorizedResponse(response, "Token expired");
                return true;
            }
            
            String email = (String) tokenInfo.get("email");
            setAuthentication(email, request);
            filterChain.doFilter(request, response);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    private boolean authenticateViaSession(HttpServletRequest request, HttpServletResponse response, 
                                         FilterChain filterChain) throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return false;
        }
        
        String email = (String) session.getAttribute("email");
        String accessToken = (String) session.getAttribute("access_token");
        String sessionIdToken = (String) session.getAttribute("id_token");
        
        if (email != null && accessToken != null) {
            setAuthentication(email, request);
            filterChain.doFilter(request, response);
            return true;
        }
        
        if (sessionIdToken != null) {
            return validateAndSetAuthentication(sessionIdToken, request, response, filterChain);
        }
        
        return false;
    }
    
    private void setAuthentication(String email, HttpServletRequest request) {
        Authentication auth = new UsernamePasswordAuthenticationToken(
            email, null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        request.setAttribute("email", email);
    }
    
    private boolean isTokenExpired(Map<String, Object> tokenInfo) {
        Long exp = (Long) tokenInfo.get("exp");
        return exp != null && exp * 1000 < System.currentTimeMillis();
    }
    
    private String extractIdToken(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (ID_TOKEN_COOKIE_NAME.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX.length());
        }
        
        return null;
    }
    
    private void sendUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}

