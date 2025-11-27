package com.esd.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class TokenService {
    
    @Value("${google.oauth.client-id}")
    private String clientId;
    
    @Value("${google.oauth.client-secret}")
    private String clientSecret;
    
    @Value("${google.oauth.token-uri}")
    private String tokenUri;
    
    @Value("${google.oauth.tokeninfo-uri}")
    private String tokenInfoUri;
    
    @Value("${google.oauth.redirect-uri}")
    private String redirectUri;
    
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * Exchange authorization code for tokens
     */
    public Map<String, String> exchangeCode(String code) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("code", code);
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);
        body.add("redirect_uri", redirectUri);
        body.add("grant_type", "authorization_code");
        
        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);
        
        ResponseEntity<String> response = restTemplate.postForEntity(tokenUri, request, String.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            Map<String, String> tokens = new HashMap<>();
            tokens.put("access_token", jsonNode.get("access_token").asText());
            tokens.put("id_token", jsonNode.get("id_token").asText());
            if (jsonNode.has("refresh_token")) {
                tokens.put("refresh_token", jsonNode.get("refresh_token").asText());
            }
            return tokens;
        } else {
            throw new RuntimeException("Failed to exchange code for tokens: " + response.getBody());
        }
    }
    
    /**
     * Validate ID token with Google
     */
    public Map<String, Object> validateIdToken(String idToken) throws Exception {
        String url = tokenInfoUri + "?id_token=" + idToken;
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            Map<String, Object> tokenInfo = new HashMap<>();
            tokenInfo.put("email", jsonNode.get("email").asText());
            tokenInfo.put("name", jsonNode.has("name") ? jsonNode.get("name").asText() : "");
            tokenInfo.put("sub", jsonNode.get("sub").asText());
            tokenInfo.put("exp", jsonNode.get("exp").asLong());
            tokenInfo.put("aud", jsonNode.get("aud").asText());
            return tokenInfo;
        } else {
            throw new RuntimeException("Failed to validate ID token: " + response.getBody());
        }
    }
    
    /**
     * Validate access token with Google
     */
    public Map<String, Object> validateAccessToken(String accessToken) throws Exception {
        String url = tokenInfoUri + "?access_token=" + accessToken;
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            Map<String, Object> tokenInfo = new HashMap<>();
            tokenInfo.put("email", jsonNode.get("email").asText());
            tokenInfo.put("name", jsonNode.has("name") ? jsonNode.get("name").asText() : "");
            tokenInfo.put("sub", jsonNode.get("sub").asText());
            tokenInfo.put("exp", jsonNode.get("exp").asLong());
            tokenInfo.put("aud", jsonNode.get("aud").asText());
            return tokenInfo;
        } else {
            throw new RuntimeException("Failed to validate access token: " + response.getBody());
        }
    }
}

