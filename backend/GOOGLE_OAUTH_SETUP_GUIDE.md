# Google OAuth Client Setup Guide

## Step-by-Step Instructions

### Step 1: Access Google Cloud Console

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Sign in with your Google account

### Step 2: Create or Select a Project

1. Click on the **project dropdown** at the top of the page
2. Click **"New Project"** (or select an existing project)
3. Enter project name: `Faculty Timetable Management` (or any name you prefer)
4. Click **"Create"**
5. Wait for the project to be created, then select it from the dropdown

### Step 3: Enable Google+ API (if needed)

1. In the left sidebar, go to **"APIs & Services"** > **"Library"**
2. Search for **"Google+ API"** or **"People API"**
3. Click on it and click **"Enable"** (if not already enabled)
4. Note: For OAuth 2.0, the basic OAuth APIs are usually enabled by default

### Step 4: Configure OAuth Consent Screen

1. In the left sidebar, go to **"APIs & Services"** > **"OAuth consent screen"**
2. Select **"External"** user type (unless you have a Google Workspace account)
3. Click **"Create"**

#### Fill in the OAuth consent screen:

**App information:**
- **App name**: `Faculty Timetable Management System`
- **User support email**: Select your email from dropdown
- **App logo**: (Optional) Upload a logo if you have one
- **Application home page**: `http://localhost:3000`
- **Application privacy policy link**: (Optional) Leave blank for development
- **Application terms of service link**: (Optional) Leave blank for development
- **Authorized domains**: Leave blank for localhost development
- **Developer contact information**: Enter your email

**Scopes:**
1. Click **"Add or Remove Scopes"**
2. Under **"Manually add scopes"**, add:
   - `openid`
   - `https://www.googleapis.com/auth/userinfo.profile`
   - `https://www.googleapis.com/auth/userinfo.email`
3. Click **"Update"**
4. Click **"Save and Continue"**

**Test users (for External apps):**
1. Click **"Add Users"**
2. Add email addresses of Google accounts you want to test with
   - **Important**: These accounts must have emails starting with `emp.` for your application
   - Example: `emp.john.smith@gmail.com`
3. Click **"Add"**
4. Click **"Save and Continue"**

**Summary:**
1. Review the information
2. Click **"Back to Dashboard"**

### Step 5: Create OAuth 2.0 Client ID

1. In the left sidebar, go to **"APIs & Services"** > **"Credentials"**
2. Click **"+ CREATE CREDENTIALS"** at the top
3. Select **"OAuth client ID"**

#### If prompted to configure consent screen:
- Click **"Configure Consent Screen"** and complete Step 4 first
- Then return to this step

#### Create OAuth Client ID:

1. **Application type**: Select **"Web application"**

2. **Name**: Enter `Faculty Timetable Web Client` (or any name)

3. **Authorized JavaScript origins**:
   - Click **"+ ADD URI"**
   - Add: `http://localhost:8080`
   - Click **"+ ADD URI"** again
   - Add: `http://localhost:3000` (for frontend if needed)

4. **Authorized redirect URIs**:
   - Click **"+ ADD URI"**
   - Add: `http://localhost:8080/api/oauth/callback`
   - **Important**: This must match exactly what's in your `application.properties`

5. Click **"CREATE"**

### Step 6: Copy Your Credentials

After creating the OAuth client:

1. A popup will appear with your **Client ID** and **Client Secret**
2. **IMPORTANT**: Copy both values immediately
   - The Client Secret will only be shown once!
   - If you lose it, you'll need to create a new client

3. Copy the values:
   ```
   Client ID: xxxxxx-xxxxx.apps.googleusercontent.com
   Client Secret: GOCSPX-xxxxxxxxxxxxx
   ```

### Step 7: Update Your Application

1. Open `src/main/resources/application.properties`

2. Replace the placeholder values:
   ```properties
   google.oauth.client-id=YOUR_CLIENT_ID_HERE
   google.oauth.client-secret=YOUR_CLIENT_SECRET_HERE
   ```

3. Example:
   ```properties
   google.oauth.client-id=123456789-abcdefghijklmnop.apps.googleusercontent.com
   google.oauth.client-secret=GOCSPX-1234567890abcdefghijklmnop
   ```

### Step 8: Verify Redirect URI Configuration

Make sure your `application.properties` has:
```properties
google.oauth.redirect-uri=http://localhost:8080/api/oauth/callback
```

This **must match exactly** with what you entered in Google Cloud Console.

## Visual Guide

### OAuth Consent Screen Configuration:
```
OAuth consent screen
├── App information
│   ├── App name: Faculty Timetable Management System
│   ├── User support email: your-email@gmail.com
│   └── Developer contact: your-email@gmail.com
├── Scopes
│   ├── openid
│   ├── profile
│   └── email
└── Test users
    └── emp.john.smith@gmail.com
        └── emp.sarah.johnson@gmail.com
```

### OAuth Client Configuration:
```
OAuth 2.0 Client ID
├── Application type: Web application
├── Name: Faculty Timetable Web Client
├── Authorized JavaScript origins
│   └── http://localhost:8080
└── Authorized redirect URIs
    └── http://localhost:8080/api/oauth/callback
```

## Important Notes

### For Development:
- ✅ Use `http://localhost:8080` (not `https`)
- ✅ Test users must be added to OAuth consent screen
- ✅ Emails must start with `emp.` for your application logic

### For Production:
- ⚠️ Use `https://yourdomain.com`
- ⚠️ Update redirect URI to production URL
- ⚠️ Add privacy policy and terms of service links
- ⚠️ Publish the app (remove "Testing" status)

### Security Best Practices:
1. **Never commit credentials to Git**
   - Add `application.properties` to `.gitignore` if it contains secrets
   - Use environment variables or Spring profiles for production

2. **Rotate credentials if exposed**
   - If Client Secret is leaked, create a new OAuth client

3. **Limit redirect URIs**
   - Only add URIs you actually use
   - Don't use wildcards in production

## Troubleshooting

### Error: "redirect_uri_mismatch"
- **Cause**: Redirect URI in code doesn't match Google Console
- **Solution**: 
  1. Check `application.properties` redirect URI
  2. Check Google Console authorized redirect URIs
  3. Ensure they match exactly (including http/https, port, path)

### Error: "access_denied"
- **Cause**: User not in test users list (for External apps)
- **Solution**: Add user email to OAuth consent screen test users

### Error: "invalid_client"
- **Cause**: Wrong Client ID or Client Secret
- **Solution**: 
  1. Verify credentials in `application.properties`
  2. Check for extra spaces or typos
  3. Regenerate if needed

### Error: "unauthorized_client"
- **Cause**: OAuth consent screen not configured
- **Solution**: Complete OAuth consent screen configuration (Step 4)

## Testing Your Setup

1. **Start your backend**:
   ```bash
   mvn spring-boot:run
   ```

2. **Start your frontend**:
   ```bash
   cd frontend
   npm run dev
   ```

3. **Test the flow**:
   - Navigate to `http://localhost:3000/login`
   - Click "Sign in with Google"
   - Should redirect to Google login
   - After login, should redirect back to your app

## Quick Reference

### Google Cloud Console URLs:
- **Main Console**: https://console.cloud.google.com/
- **Credentials**: https://console.cloud.google.com/apis/credentials
- **OAuth Consent Screen**: https://console.cloud.google.com/apis/credentials/consent

### Required Configuration:
```
Google Cloud Console:
├── OAuth Consent Screen: Configured
├── OAuth Client ID: Created
└── Redirect URI: http://localhost:8080/api/oauth/callback

Your Application:
├── application.properties: Client ID and Secret added
└── Redirect URI matches Google Console
```

## Next Steps

After setting up Google OAuth:
1. ✅ Update `application.properties` with your credentials
2. ✅ Test the login flow
3. ✅ Verify email validation (emp. prefix)
4. ✅ Test logout functionality
5. ✅ Verify protected endpoints require authentication

---

**Need Help?**
- Check the [Google OAuth 2.0 Documentation](https://developers.google.com/identity/protocols/oauth2)
- Review error messages in browser console and backend logs
- Verify all configuration matches exactly

