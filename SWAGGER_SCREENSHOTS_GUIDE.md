# Swagger UI Screenshots Guide

This guide will help you capture full-screen screenshots of the Swagger UI documentation for the Chat Application API.

## 🚀 Prerequisites

1. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Verify the application is running**:
   - Main page: http://localhost:8080/
   - Swagger UI: http://localhost:8080/swagger-ui/index.html
   - API Docs: http://localhost:8080/api-docs

## 📸 Screenshots to Capture

### 1. Main Swagger UI Overview (`swagger-overview.png`)

**URL**: http://localhost:8080/swagger-ui/index.html

**What to capture**:
- Full browser window showing the complete Swagger UI interface
- API title: "Chat Application API"
- Version: "1.0.0"
- Description: "Real-Time Chat Application with WebSockets using Spring Boot"
- Both tag sections: "Authentication" and "Chat Rooms"
- Security scheme information

**Instructions**:
1. Open the Swagger UI URL in full-screen mode
2. Ensure both API sections are visible
3. Take a full-screen screenshot
4. Save as `screenshots/swagger-overview.png`

### 2. Authentication Endpoints (`swagger-auth-endpoints.png`)

**What to capture**:
- Expand the "Authentication" section
- Show both endpoints:
  - `POST /api/auth/register` - Register a new user
  - `POST /api/auth/login` - User login
- Click on one endpoint to show the detailed view with:
  - Request body schema
  - Response codes (200, 400)
  - Example request/response

**Instructions**:
1. Click on the "Authentication" tag to expand it
2. Click on `POST /api/auth/register` to expand details
3. Show the request body schema (RegisterRequest)
4. Show response examples
5. Take a full-screen screenshot
6. Save as `screenshots/swagger-auth-endpoints.png`

### 3. Chat Room Endpoints (`swagger-chatroom-endpoints.png`)

**What to capture**:
- Expand the "Chat Rooms" section
- Show all 5 endpoints:
  - `GET /api/rooms` - Get all chat rooms
  - `POST /api/rooms` - Create a new chat room
  - `GET /api/rooms/{id}` - Get chat room by ID
  - `POST /api/rooms/{id}/join` - Join a chat room
  - `GET /api/rooms/{id}/messages` - Get room messages
- Expand one endpoint to show security requirements (🔒 Bearer Authentication)

**Instructions**:
1. Click on the "Chat Rooms" tag to expand it
2. Click on `GET /api/rooms` to show details
3. Highlight the security requirement (lock icon)
4. Show the response schema (array of ChatRoom)
5. Take a full-screen screenshot
6. Save as `screenshots/swagger-chatroom-endpoints.png`

### 4. API Models & Schemas (`swagger-models-schemas.png`)

**What to capture**:
- Scroll down to the "Schemas" section at the bottom
- Expand all model definitions:
  - `AuthResponse` - JWT token response
  - `ChatMessage` - WebSocket message format
  - `ChatRoom` - Chat room entity
  - `LoginRequest` - Login credentials
  - `Message` - Chat message entity
  - `RegisterRequest` - Registration data
- Show the complete field definitions with types

**Instructions**:
1. Scroll to the bottom of the Swagger UI page
2. Find the "Schemas" section
3. Click to expand all schema models
4. Show field names, types, and descriptions
5. Take a full-screen screenshot
6. Save as `screenshots/swagger-models-schemas.png`

### 5. Security Configuration (`swagger-security-config.png`)

**What to capture**:
- Click the "Authorize" button (🔒) at the top right
- Show the authorization modal with:
  - Bearer Authentication scheme
  - JWT token input field
  - Description: "Enter JWT token"
  - Bearer format specification

**Instructions**:
1. Click the "Authorize" button in the top-right corner
2. Show the authorization dialog
3. Highlight the Bearer Authentication section
4. Show the token input field
5. Take a screenshot of the modal
6. Save as `screenshots/swagger-security-config.png`

### 6. API Testing Example (`swagger-api-testing.png`) - Optional

**What to capture**:
- Demonstrate actual API testing
- Register a new user through Swagger UI
- Show the "Try it out" functionality
- Display request/response examples

**Instructions**:
1. Click "Try it out" on `POST /api/auth/register`
2. Fill in example data:
   ```json
   {
     "username": "demo_user",
     "password": "demo123"
   }
   ```
3. Click "Execute"
4. Show the response with JWT token
5. Take a screenshot showing the complete flow
6. Save as `screenshots/swagger-api-testing.png`

## 📋 Screenshot Specifications

- **Format**: PNG
- **Resolution**: Minimum 1920x1080 (Full HD)
- **Browser**: Use Chrome or Firefox for consistency
- **Zoom Level**: 100% (default)
- **Quality**: High quality, readable text
- **File Naming**: Use exact filenames as specified above

## 🔧 Browser Setup Tips

1. **Use Incognito/Private Mode**: For clean screenshots without extensions
2. **Hide Bookmarks Bar**: For more screen space
3. **Full Screen Mode**: Press F11 for maximum viewport
4. **Consistent Styling**: Use the same browser for all screenshots

## 📁 File Organization

Place all screenshots in the `screenshots/` directory:

```
screenshots/
├── README.md
├── swagger-overview.png
├── swagger-auth-endpoints.png
├── swagger-chatroom-endpoints.png
├── swagger-models-schemas.png
├── swagger-security-config.png
└── swagger-api-testing.png (optional)
```

## ✅ Verification Checklist

After taking screenshots, verify:

- [ ] All images are in PNG format
- [ ] File names match exactly as specified
- [ ] Images are high resolution and readable
- [ ] All required UI elements are visible
- [ ] Screenshots show the complete sections
- [ ] Images are referenced correctly in README.md

## 🚀 Next Steps

After capturing all screenshots:

1. **Update README.md**: Ensure all image references work
2. **Test Documentation**: View the complete README with images
3. **Commit Changes**: Add screenshots to version control
4. **Push to GitHub**: Make the repository public-ready

## 📞 Support

If you encounter any issues:
- Ensure the application is running on port 8080
- Check that Swagger UI loads correctly
- Verify all endpoints are accessible
- Confirm security configuration allows Swagger access

The Swagger UI should be fully functional and ready for documentation screenshots!