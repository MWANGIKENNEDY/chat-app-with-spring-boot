# Real-Time Chat Application

A modern real-time chat application built with Spring Boot, WebSockets, JWT authentication, and comprehensive API documentation using Swagger UI.

## 🚀 Features

- **Real-time messaging** using WebSockets
- **JWT-based authentication** for secure user sessions
- **Multiple chat rooms** support
- **RESTful API** with comprehensive documentation
- **H2 in-memory database** for development
- **Swagger UI** for interactive API testing
- **Spring Security** integration
- **Responsive design** ready

## 🛠️ Technology Stack

- **Backend**: Spring Boot 4.0.0
- **Security**: Spring Security with JWT
- **Database**: H2 (in-memory)
- **WebSockets**: Spring WebSocket with STOMP
- **API Documentation**: SpringDoc OpenAPI 3 (Swagger)
- **Build Tool**: Maven
- **Java Version**: 17

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## 🔧 Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd chat-appms
   ```

2. **Build the project**
   ```bash
   ./mvnw clean compile
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the application**
   - Application: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui/index.html
   - H2 Console: http://localhost:8080/h2-console
   - API Docs (JSON): http://localhost:8080/api-docs

## 📚 API Documentation

The application provides comprehensive API documentation through Swagger UI. Below are screenshots of the main API documentation sections:

### 🔐 Authentication Endpoints

![Authentication API](screenshots/swagger-auth-endpoints.png)

The authentication section includes:
- **POST /api/auth/register** - Register a new user
- **POST /api/auth/login** - User login with JWT token response

### 🏠 Chat Room Management

![Chat Rooms API](screenshots/swagger-chatroom-endpoints.png)

Chat room management endpoints:
- **GET /api/rooms** - Retrieve all chat rooms
- **POST /api/rooms** - Create a new chat room
- **GET /api/rooms/{id}** - Get specific chat room details
- **POST /api/rooms/{id}/join** - Join a chat room
- **GET /api/rooms/{id}/messages** - Get messages from a room

### 📊 API Models & Schemas

![API Models](screenshots/swagger-models-schemas.png)

The API includes well-defined models:
- **RegisterRequest** - User registration data
- **LoginRequest** - User login credentials
- **AuthResponse** - JWT token response
- **ChatRoom** - Chat room entity
- **Message** - Chat message entity
- **ChatMessage** - WebSocket message DTO

### 🔒 Security Configuration

![Security Schema](screenshots/swagger-security-config.png)

JWT Bearer token authentication is configured for protected endpoints with:
- Bearer token format
- JWT token validation
- Secure endpoint protection

## 🌐 API Endpoints

### Authentication
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "john_doe",
  "password": "securePassword123"
}
```

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "securePassword123"
}
```

### Chat Rooms
```http
GET /api/rooms
Authorization: Bearer <jwt-token>
```

```http
POST /api/rooms
Authorization: Bearer <jwt-token>
Content-Type: application/json

{
  "name": "General Discussion"
}
```

## 🔌 WebSocket Integration

The application uses STOMP over WebSocket for real-time messaging:

- **Connection Endpoint**: `/ws`
- **Message Destination**: `/app/chat.sendMessage`
- **Subscribe Topic**: `/topic/room.{roomId}`
- **User Join**: `/app/chat.addUser`
- **User Leave**: `/app/chat.leave`

### WebSocket Message Format
```json
{
  "type": "MESSAGE",
  "roomId": 1,
  "senderId": 123,
  "senderUsername": "john_doe",
  "content": "Hello everyone!",
  "timestamp": "2025-12-25 05:16:08"
}
```

## 🗄️ Database Schema

The application uses H2 in-memory database with the following entities:

### Users Table
- `id` (Primary Key)
- `username` (Unique)
- `password` (Encrypted)

### Chat Rooms Table
- `id` (Primary Key)
- `name` (Unique)

### Messages Table
- `id` (Primary Key)
- `room_id` (Foreign Key)
- `sender_id` (Foreign Key)
- `content`
- `timestamp`

## 🔐 Security Features

- **JWT Authentication**: Stateless authentication using JSON Web Tokens
- **Password Encryption**: BCrypt password hashing
- **CORS Configuration**: Cross-origin resource sharing enabled
- **Endpoint Protection**: Secured API endpoints with role-based access
- **WebSocket Security**: Authenticated WebSocket connections

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/chat_appms/chat_appms/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # Data repositories
│   │   ├── security/       # Security configuration
│   │   └── service/        # Business logic services
│   └── resources/
│       └── application.properties
└── test/
    └── java/               # Test classes
```

## 🚀 Deployment

### Development
```bash
./mvnw spring-boot:run
```

### Production Build
```bash
./mvnw clean package
java -jar target/chat-appms-0.0.1-SNAPSHOT.jar
```

### Docker (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/chat-appms-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 🧪 Testing

Run the test suite:
```bash
./mvnw test
```

## 📝 Configuration

Key configuration properties in `application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:h2:file:./data/chatdb
spring.jpa.hibernate.ddl-auto=update

# JWT Configuration
jwt.secret=mySecretKeyForJWTTokenGeneration12345678901234567890
jwt.expiration=86400000

# Swagger Configuration
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Authors

- **Chat App Team** - *Initial work* - [support@chatapp.com](mailto:support@chatapp.com)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- SpringDoc OpenAPI for comprehensive API documentation
- H2 Database for lightweight development database
- JWT.io for JWT token standards

---

**Note**: This application is configured for development use with H2 in-memory database. For production deployment, configure a persistent database like PostgreSQL or MySQL.