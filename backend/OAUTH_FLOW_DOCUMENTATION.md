# Custom OAuth Flow Documentation

## Overview

This application implements a custom Google OAuth 2.0 flow with manual token handling, validation, and session management.

## Flow Diagram

```
1. User clicks "Sign in with Google"
   ↓
2. Frontend redirects to /api/oauth/login
   ↓
3. OAuthController.login() builds Google OAuth URL and redirects to Google
   ↓
4. User authenticates with Google
   ↓
5. Google redirects to /api/oauth/callback with authorization code
   ↓
6. OAuthController.callback() exchanges code for tokens
   ↓
7. TokenService validates ID token with Google
   ↓
8. FacultyService validates email (emp. prefix + database check)
   ↓
9. Tokens stored: Access token in session, ID token in HTTP-only cookie
   ↓
10. User redirected to frontend /timetable
```

## Components

### 1. SecurityConfig
- **Location**: `src/main/java/com/esd/config/SecurityConfig.java`
- **Purpose**: Configures Spring Security filter chain
- **Key Features**:
  - Adds `JwtAuthenticationFilter` before authentication
  - Allows public access to `/api/oauth/**` endpoints
  - Configures CORS for frontend
  - Uses session-based authentication (not stateless)

### 2. OAuthController
- **Location**: `src/main/java/com/esd/controller/OAuthController.java`
- **Endpoints**:
  - `GET /api/oauth/login` - Initiates OAuth flow, redirects to Google
  - `GET /api/oauth/callback` - Handles Google callback, exchanges code for tokens
  - `POST /api/oauth/signout` - Logs out user, clears tokens and session

### 3. TokenService
- **Location**: `src/main/java/com/esd/service/TokenService.java`
- **Methods**:
  - `exchangeCode(String code)` - Exchanges authorization code for access token, ID token, and refresh token
  - `validateIdToken(String idToken)` - Validates ID token with Google's tokeninfo endpoint
  - `validateAccessToken(String accessToken)` - Validates access token with Google's tokeninfo endpoint

### 4. JwtAuthenticationFilter
- **Location**: `src/main/java/com/esd/filter/JwtAuthenticationFilter.java`
- **Purpose**: Validates ID token on every protected request
- **Process**:
  1. Extracts ID token from cookie or Authorization header
  2. Validates token with Google's tokeninfo endpoint
  3. Checks token expiration
  4. Stores user info in request attributes
  5. Allows request to proceed if valid, rejects if invalid

### 5. FacultyService
- **Location**: `src/main/java/com/esd/service/FacultyService.java`
- **Method**: `validateOAuthEmail(String email)`
- **Validation**:
  - Checks if email starts with "emp."
  - Checks if email exists in Employees table
  - Returns LoginResponse with faculty info if valid

## Token Storage

### ID Token
- **Storage**: HTTP-only cookie named `id_token`
- **Lifetime**: 1 hour (3600 seconds)
- **Security**: HttpOnly flag prevents JavaScript access
- **Usage**: Sent automatically with every request to backend

### Access Token
- **Storage**: Server-side HTTP session
- **Key**: `access_token`
- **Usage**: Can be used for additional Google API calls if needed

### Refresh Token
- **Storage**: Server-side HTTP session (only on first login)
- **Key**: `refresh_token`
- **Usage**: Can be used to refresh access token when expired

## Request Flow for Protected Endpoints

```
1. Frontend makes API request (e.g., GET /api/faculty/1/timetable)
   ↓
2. Request enters SecurityConfig
   ↓
3. JwtAuthenticationFilter intercepts request
   ↓
4. Filter extracts ID token from cookie
   ↓
5. Filter calls TokenService.validateIdToken()
   ↓
6. TokenService validates with Google's tokeninfo endpoint
   ↓
7. If valid: Request proceeds to controller
   ↓
8. If invalid: Returns 401 Unauthorized
```

## Logout Flow

```
1. User clicks "Logout" button
   ↓
2. Frontend calls POST /api/oauth/signout
   ↓
3. OAuthController.signout() executes:
   - Deletes id_token cookie (sets MaxAge=0)
   - Invalidates HTTP session (removes access_token, refresh_token)
   ↓
4. Frontend clears local storage
   ↓
5. User redirected to /login
```

## Configuration

### application.properties

```properties
# Google OAuth Configuration
google.oauth.client-id=YOUR_GOOGLE_CLIENT_ID
google.oauth.client-secret=YOUR_GOOGLE_CLIENT_SECRET
google.oauth.authorization-uri=https://accounts.google.com/o/oauth2/v2/auth
google.oauth.token-uri=https://oauth2.googleapis.com/token
google.oauth.tokeninfo-uri=https://oauth2.googleapis.com/tokeninfo
google.oauth.redirect-uri=http://localhost:8080/api/oauth/callback
google.oauth.scope=openid profile email

# Frontend URL
frontend.url=http://localhost:3000
```

## Security Considerations

1. **HTTP-only Cookies**: ID token stored in HTTP-only cookie prevents XSS attacks
2. **Token Validation**: Every request validates token with Google (not just signature check)
3. **Email Validation**: Only emails starting with "emp." and existing in database are allowed
4. **Session Management**: Access and refresh tokens stored server-side, not exposed to client
5. **CORS Configuration**: Properly configured to allow credentials from frontend

## Error Handling

- **Missing Token**: Returns 401 with "Missing authentication token"
- **Invalid Token**: Returns 401 with "Invalid token: [error message]"
- **Expired Token**: Returns 401 with "Token expired"
- **Email Validation Failed**: Redirects to login with error message
- **OAuth Exchange Failed**: Redirects to login with error message

## Testing

1. Start backend: `mvn spring-boot:run`
2. Start frontend: `cd frontend && npm run dev`
3. Navigate to `http://localhost:3000/login`
4. Click "Sign in with Google"
5. Authenticate with Google account (email must start with "emp.")
6. Should redirect to timetable page
7. API calls should work automatically (cookie sent with requests)
8. Click logout to test signout flow

