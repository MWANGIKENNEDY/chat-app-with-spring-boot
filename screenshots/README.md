# Screenshots Directory

This directory contains screenshots of the Swagger UI documentation for the Chat Application API.

## Required Screenshots

To complete the documentation, please take the following full-screen screenshots of the Swagger UI:

### 1. Authentication Endpoints (`swagger-auth-endpoints.png`)
- Navigate to: http://localhost:8080/swagger-ui/index.html
- Expand the "Authentication" section
- Show both POST endpoints:
  - `/api/auth/register` - Register a new user
  - `/api/auth/login` - User login
- Include the request/response schemas
- Take a full-screen screenshot

### 2. Chat Room Endpoints (`swagger-chatroom-endpoints.png`)
- In the same Swagger UI page
- Expand the "Chat Rooms" section
- Show all endpoints:
  - `GET /api/rooms` - Get all chat rooms
  - `POST /api/rooms` - Create a new chat room
  - `GET /api/rooms/{id}` - Get chat room by ID
  - `POST /api/rooms/{id}/join` - Join a chat room
  - `GET /api/rooms/{id}/messages` - Get room messages
- Include the security requirements (Bearer Authentication)
- Take a full-screen screenshot

### 3. API Models & Schemas (`swagger-models-schemas.png`)
- Scroll down to the "Schemas" section at the bottom of the Swagger UI
- Expand all model definitions:
  - `AuthResponse`
  - `ChatMessage`
  - `ChatRoom`
  - `LoginRequest`
  - `Message`
  - `RegisterRequest`
- Show the complete model structures with field types
- Take a full-screen screenshot

### 4. Security Configuration (`swagger-security-config.png`)
- Show the security scheme configuration
- Display the "Bearer Authentication" section
- Include the JWT token input field
- Show how to authorize requests with JWT tokens
- Take a full-screen screenshot

## How to Take Screenshots

1. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Open Swagger UI**:
   - Navigate to: http://localhost:8080/swagger-ui/index.html

3. **Take screenshots**:
   - Use full-screen mode for better visibility
   - Ensure all relevant sections are expanded
   - Save as PNG format with the exact filenames listed above
   - Place all screenshots in this `screenshots/` directory

4. **Verify documentation**:
   - Check that all screenshots are referenced correctly in the main README.md
   - Ensure images display properly when viewing the README

## Screenshot Guidelines

- **Resolution**: Use high resolution (at least 1920x1080)
- **Format**: PNG format for better quality
- **Content**: Show complete sections without truncation
- **Clarity**: Ensure text is readable and UI elements are clearly visible
- **Consistency**: Use the same browser and zoom level for all screenshots

## Alternative: API Testing Screenshots

If you prefer to show the API in action, you can also include screenshots of:
- Making actual API calls through Swagger UI
- Response examples with real data
- Authentication flow with JWT tokens
- WebSocket connection examples

These would provide additional value to developers using the API.