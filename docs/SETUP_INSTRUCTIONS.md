# Setup Instructions

## Backend Setup

### Prerequisites
- Java 11+
- Maven 3.6+
- MySQL 8.0+

### Steps

1. Create Database
```bash
mysql -u root -p
CREATE DATABASE study_planner CHARACTER SET utf8mb4;
```

2. Configure Backend
```bash
cd backend
```
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/study_planner
spring.datasource.username=root
spring.datasource.password=your_password
jwt.secret=your_jwt_secret_key_min_32_chars
```

3. Build and Run
```bash
mvn clean install
mvn spring-boot:run
```

Server: `http://localhost:8080/api`

## Frontend Setup

### Prerequisites
- Android Studio 4.0+
- Android SDK API 24+
- Gradle 7.0+

### Steps

1. Open in Android Studio
```bash
File → Open → Select 'frontend' folder
```

2. Configure API Endpoint
Edit `ApiClient.java`:
```java
private static final String BASE_URL = "http://10.0.2.2:8080/api/"; // Emulator
// Or: "http://your_device_ip:8080/api/"; // Device
```

3. Build and Run
```bash
Build → Make Project
Run → Run 'app'
```
