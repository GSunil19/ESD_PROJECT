# ESD Project - Faculty Timetable Management System

This project is separated into frontend and backend components.

## Project Structure

```
ESD/
├── backend/          # Spring Boot Backend Application
│   ├── src/          # Java source code
│   ├── pom.xml       # Maven configuration
│   └── target/       # Compiled classes
│
└── frontend/         # React + TypeScript Frontend Application
    ├── src/          # React source code
    ├── package.json  # Node.js dependencies
    └── vite.config.ts # Vite configuration
```

## Backend

The backend is a Spring Boot application running on port 8080.

### Setup
1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

3. The API will be available at `http://localhost:8080`

### Documentation
- See `backend/GOOGLE_OAUTH_SETUP_GUIDE.md` for OAuth setup
- See `backend/OAUTH_FLOW_DOCUMENTATION.md` for OAuth flow details
- See `backend/SWAGGER_GUIDE.md` for API documentation

## Frontend

The frontend is a React + TypeScript application running on port 3000.

### Setup
1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Run the development server:
   ```bash
   npm run dev
   ```

4. The application will be available at `http://localhost:3000`

## Features

- Google OAuth2 authentication for faculty
- Faculty timetable management
- Course and student management
- Real-time course enrollment viewing

## Requirements

- Java 17+
- Maven 3.6+
- Node.js 16+
- MySQL Database

