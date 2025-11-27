# Google OAuth Setup Guide

## Prerequisites
- Google Cloud Platform account
- Access to Google Cloud Console

## Step 1: Create Google OAuth Credentials

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Navigate to **APIs & Services** > **Credentials**
4. Click **Create Credentials** > **OAuth client ID**
5. If prompted, configure the OAuth consent screen:
   - Choose **External** user type
   - Fill in required information (App name, User support email, Developer contact)
   - Add scopes: `openid`, `profile`, `email`
   - Add test users (your Google accounts with emp.* emails)
6. Create OAuth client ID:
   - Application type: **Web application**
   - Name: Faculty Timetable Management
   - Authorized JavaScript origins:
     - `http://localhost:8080`
   - Authorized redirect URIs:
     - `http://localhost:8080/login/oauth2/code/google`

## Step 2: Update Application Properties

Update `src/main/resources/application.properties`:

```properties
# Replace with your actual Google OAuth credentials
spring.security.oauth2.client.registration.google.client-id=YOUR_CLIENT_ID_HERE
spring.security.oauth2.client.registration.google.client-secret=YOUR_CLIENT_SECRET_HERE
```

## Step 3: Update Employee Emails

All employee emails in the database must start with `emp.` prefix.

Example:
- ✅ `emp.john.smith@university.edu`
- ✅ `emp.sarah.johnson@university.edu`
- ❌ `john.smith@university.edu` (will be rejected)

## Step 4: Create Google Accounts for Testing

For testing purposes, you need Google accounts with emails starting with `emp.`:

1. Create Google accounts with emails like:
   - `emp.john.smith@gmail.com`
   - `emp.sarah.johnson@gmail.com`
   - etc.

2. Update the Employee table in your database to match these emails:
   ```sql
   UPDATE Employees SET email = 'emp.john.smith@gmail.com' WHERE employee_id = 1;
   UPDATE Employees SET email = 'emp.sarah.johnson@gmail.com' WHERE employee_id = 2;
   ```

   OR update the DataLoader.java to use Gmail addresses with `emp.` prefix.

## Step 5: Testing

1. Start the backend server
2. Start the frontend server
3. Navigate to `http://localhost:3000/login`
4. Click "Sign in with Google"
5. Select a Google account with email starting with `emp.`
6. If the email matches an employee in the database, you'll be redirected to the timetable

## Security Notes

- Only emails starting with `emp.` are allowed to login
- The email must exist in the Employees table
- OAuth flow validates both conditions before granting access
- Failed authentication redirects back to login with error message

## Troubleshooting

### "Access denied. Only employees with email prefix 'emp.' are allowed"
- Your Google account email doesn't start with `emp.`
- Solution: Use a Google account with email starting with `emp.`

### "Email not found in employee database"
- Your email starts with `emp.` but doesn't exist in the Employees table
- Solution: Add your email to the Employees table or update existing employee email

### OAuth redirect not working
- Check that redirect URI in Google Console matches exactly: `http://localhost:8080/login/oauth2/code/google`
- Ensure backend is running on port 8080

### CORS errors
- Verify `frontend.url` in `application.properties` matches your frontend URL
- Check SecurityConfig.java CORS configuration

