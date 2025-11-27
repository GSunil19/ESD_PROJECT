# Swagger UI Testing Guide

## Step 1: Start the Application

### Option A: Using Maven
```bash
mvn spring-boot:run
```

### Option B: Using IDE
- Right-click on `EsdProjectApplication.java`
- Select "Run" or "Debug"

### Option C: Using JAR
```bash
mvn clean package
java -jar target/esd-project-1.0.0.jar
```

## Step 2: Access Swagger UI

Once the application is running, open your browser and navigate to:

**Swagger UI URL:** `http://localhost:8080/swagger-ui/index.html`

**Alternative URLs:**
- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/swagger-ui/`

**OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

## Step 3: Test Endpoints in Swagger UI

### 1. Faculty Login

**Endpoint:** `POST /api/faculty/login`

**Steps:**
1. Find the "Faculty Controller" section in Swagger UI
2. Click on `POST /api/faculty/login`
3. Click "Try it out" button
4. In the Request body, enter:
```json
{
  "email": "john.smith@university.edu",
  "password": "password123"
}
```
5. Click "Execute"
6. Check the response - you should get:
   - Status: 200 OK
   - Response body with faculty details including `employeeId`

**Sample Test Credentials:**
- Email: `john.smith@university.edu`, Password: `password123` (Employee ID: 1)
- Email: `sarah.johnson@university.edu`, Password: `password123` (Employee ID: 2)
- Email: `michael.brown@university.edu`, Password: `password123` (Employee ID: 3)
- Email: `emily.davis@university.edu`, Password: `password123` (Employee ID: 4)

### 2. Get Faculty Timetable

**Endpoint:** `GET /api/faculty/{facultyId}/timetable`

**Steps:**
1. Click on `GET /api/faculty/{facultyId}/timetable`
2. Click "Try it out"
3. Enter `facultyId` (e.g., `1` for John Smith)
4. Click "Execute"
5. View the response - you'll see all courses with:
   - Course code, name, year, term, credits
   - Day, time, room number
   - Specializations

**Example:**
- `facultyId`: `1` (John Smith teaches CS101, CS201, CS301, CS401)

### 3. Get Students by Course

**Endpoint:** `GET /api/faculty/{facultyId}/courses/{courseId}/students`

**Steps:**
1. Click on `GET /api/faculty/{facultyId}/courses/{courseId}/students`
2. Click "Try it out"
3. Enter:
   - `facultyId`: `1` (John Smith)
   - `courseId`: `1` (CS101 - Introduction to Programming)
4. Click "Execute"
5. View the response - list of students enrolled in that course

**Example:**
- `facultyId`: `1`
- `courseId`: `1` (CS101) - Returns students: Alice, Bob, Diana, Julia

## Testing Flow

### Complete Testing Sequence:

1. **Login First:**
   ```
   POST /api/faculty/login
   Body: {
     "email": "john.smith@university.edu",
     "password": "password123"
   }
   ```
   **Note the `employeeId` from response** (e.g., `1`)

2. **Get Timetable:**
   ```
   GET /api/faculty/1/timetable
   ```
   **Note the `courseId` from any course** (e.g., `1` for CS101)

3. **Get Students for a Course:**
   ```
   GET /api/faculty/1/courses/1/students
   ```

## Troubleshooting

### If Swagger UI doesn't load:
1. Check if application is running on port 8080
2. Verify no errors in console
3. Try: `http://localhost:8080/swagger-ui/index.html`

### If endpoints return errors:
1. **Database Connection:** Ensure MySQL is running and database `ESDPROJECT` exists
2. **Data Loading:** Check console for "Dummy data loaded successfully!" message
3. **Port Conflict:** Change port in `application.properties` if 8080 is busy

### Common Issues:
- **401 Unauthorized:** Wrong email/password
- **404 Not Found:** Invalid facultyId or courseId
- **Empty Array:** Faculty doesn't teach that course or no students enrolled

## Swagger UI Features

1. **Schema View:** Click on any model to see the structure
2. **Try it out:** Test endpoints directly
3. **Response Examples:** See sample responses
4. **Download:** Export OpenAPI specification
5. **Authorize:** If you add authentication later

## Quick Test Data Reference

**Faculty IDs:**
- 1: John Smith (Computer Science)
- 2: Sarah Johnson (Mathematics)
- 3: Michael Brown (Physics)
- 4: Emily Davis (Computer Science)

**Course IDs:**
- 1: CS101 - Introduction to Programming
- 2: CS201 - Data Structures
- 3: CS301 - Database Systems
- 4: MATH101 - Calculus I
- 5: MATH201 - Linear Algebra
- 6: PHYS101 - Mechanics
- 7: CS401 - Software Engineering
- 8: CS302 - Operating Systems

