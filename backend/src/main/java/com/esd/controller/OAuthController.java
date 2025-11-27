package com.esd.controller;

import com.esd.dto.LoginResponse;
import com.esd.service.FacultyService;
import com.esd.service.TokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
public class OAuthController {
    
    @Autowired
    private TokenService tokenService;
    
    @Autowired
    private FacultyService facultyService;
    
    @Value("${google.oauth.client-id}")
    private String clientId;
    
    @Value("${google.oauth.authorization-uri}")
    private String authorizationUri;
    
    @Value("${google.oauth.redirect-uri}")
    private String redirectUri;
    
    @Value("${google.oauth.scope}")
    private String scope;
    
    @Value("${frontend.url}")
    private String frontendUrl;
    
    /**
     * Step 1: User hits /login
     * Builds Google OAuth authorization URL and redirects user to Google
     */
    @GetMapping("/login")
    public void login(HttpServletResponse response) throws IOException {
        String state = java.util.UUID.randomUUID().toString();
        
        String authUrl = authorizationUri +
                "?client_id=" + clientId +
                "&redirect_uri=" + URLEncoder.encode(redirectUri, StandardCharsets.UTF_8) +
                "&response_type=code" +
                "&scope=" + URLEncoder.encode(scope, StandardCharsets.UTF_8) +
                "&access_type=offline" +
                "&prompt=consent" +
                "&state=" + state;
        
        response.sendRedirect(authUrl);
    }
    
    /**
     * Step 2 & 3: Google callback - exchange code for tokens
     */
    @GetMapping("/oauth2/callback")
    public void callback(
            @RequestParam String code,
            @RequestParam(required = false) String state,
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {
        
        try {
            // Exchange authorization code for tokens
            Map<String, String> tokens = tokenService.exchangeCode(code);
            
            // Validate ID token and get user info
            Map<String, Object> tokenInfo = tokenService.validateIdToken(tokens.get("id_token"));
            String email = (String) tokenInfo.get("email");
            
            // Validate email with faculty. prefix and check in database
            var loginResponse = facultyService.validateOAuthEmail(email);
            
            if (!loginResponse.isSuccess()) {
                // Redirect to login with error
                response.sendRedirect(frontendUrl + "/login?error=" + 
                        URLEncoder.encode(loginResponse.getMessage(), StandardCharsets.UTF_8));
                return;
            }
            
            // Store tokens in session
            HttpSession session = request.getSession(true);
            session.setAttribute("access_token", tokens.get("access_token"));
            if (tokens.containsKey("refresh_token")) {
                session.setAttribute("refresh_token", tokens.get("refresh_token"));
            }
            session.setAttribute("email", email);
            session.setAttribute("employeeId", loginResponse.getEmployeeId());
            
            // Store ID token in HTTP-only cookie and session
            Cookie idTokenCookie = new Cookie("id_token", tokens.get("id_token"));
            idTokenCookie.setHttpOnly(true);
            idTokenCookie.setSecure(false); // Set to true in production with HTTPS
            idTokenCookie.setPath("/");
            idTokenCookie.setMaxAge(3600); // 1 hour
            response.addCookie(idTokenCookie);
            
            session.setMaxInactiveInterval(3600); // 1 hour
            session.setAttribute("id_token", tokens.get("id_token"));
            
            String redirectUrl = buildRedirectUrl(loginResponse);
            response.sendRedirect(redirectUrl);
            
        } catch (Exception e) {
            String errorMessage = "Authentication failed: " + 
                    (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName());
            response.sendRedirect(frontendUrl + "/login?error=" + 
                    URLEncoder.encode(errorMessage, StandardCharsets.UTF_8));
        }
    }
    
    private String buildRedirectUrl(LoginResponse loginResponse) {
        return frontendUrl + "/login?employeeId=" + loginResponse.getEmployeeId() +
                "&firstName=" + URLEncoder.encode(
                    loginResponse.getFirstName() != null ? loginResponse.getFirstName() : "", 
                    StandardCharsets.UTF_8) +
                "&lastName=" + URLEncoder.encode(
                    loginResponse.getLastName() != null ? loginResponse.getLastName() : "", 
                    StandardCharsets.UTF_8) +
                "&email=" + URLEncoder.encode(
                    loginResponse.getEmail() != null ? loginResponse.getEmail() : "", 
                    StandardCharsets.UTF_8) +
                "&title=" + URLEncoder.encode(
                    loginResponse.getTitle() != null ? loginResponse.getTitle() : "", 
                    StandardCharsets.UTF_8) +
                "&department=" + URLEncoder.encode(
                    loginResponse.getDepartment() != null ? loginResponse.getDepartment() : "", 
                    StandardCharsets.UTF_8);
    }
    
    @PostMapping("/signout")
    public ResponseEntity<?> signout(HttpServletRequest request, HttpServletResponse response) {
        Cookie idTokenCookie = new Cookie("id_token", null);
        idTokenCookie.setHttpOnly(true);
        idTokenCookie.setPath("/");
        idTokenCookie.setMaxAge(0);
        response.addCookie(idTokenCookie);
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        return ResponseEntity.ok().build();
    }
}

