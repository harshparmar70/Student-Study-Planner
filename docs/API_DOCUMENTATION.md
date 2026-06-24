# API Documentation

## Base URL
`http://localhost:8080/api`

## Authentication Endpoints

### Register
**POST** `/auth/register`

```json
{
  "username": "student123",
  "email": "student@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

**Response (201):**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "username": "student123",
    "email": "student@example.com"
  }
}
```

### Login
**POST** `/auth/login`

```json
{
  "username": "student123",
  "password": "password123"
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "user": {
      "id": 1,
      "username": "student123",
      "email": "student@example.com"
    }
  }
}
```

### Logout
**POST** `/auth/logout`

**Headers:** `Authorization: Bearer <token>`

**Response (200):**
```json
{
  "success": true,
  "message": "Logout successful"
}
```

## Study Task Endpoints

### Create Task
**POST** `/study-tasks`

**Headers:** `Authorization: Bearer <token>`

```json
{
  "subjectId": 1,
  "taskTitle": "Complete Chapter 5",
  "taskDate": "2024-06-25",
  "priority": "HIGH"
}
```

### Get All Tasks
**GET** `/study-tasks?date=2024-06-25`

**Headers:** `Authorization: Bearer <token>`

### Update Task
**PUT** `/study-tasks/{id}`

### Mark Complete
**PATCH** `/study-tasks/{id}/complete`

### Delete Task
**DELETE** `/study-tasks/{id}`

## Assignment Endpoints

### Create Assignment
**POST** `/assignments`

```json
{
  "subjectId": 1,
  "assignmentTitle": "Project Report",
  "dueDate": "2024-06-30",
  "totalMarks": 100
}
```

### Get All Assignments
**GET** `/assignments?status=IN_PROGRESS`

### Update Assignment
**PUT** `/assignments/{id}`

### Delete Assignment
**DELETE** `/assignments/{id}`

## Exam Endpoints

### Create Exam
**POST** `/exams`

```json
{
  "subjectId": 1,
  "examTitle": "Midterm Exam",
  "examDate": "2024-07-15",
  "totalMarks": 50
}
```

### Get All Exams
**GET** `/exams?examDate=2024-07-15`

### Update Exam
**PUT** `/exams/{id}`

### Delete Exam
**DELETE** `/exams/{id}`

## Attendance Endpoints

### Record Attendance
**POST** `/attendance`

```json
{
  "subjectId": 1,
  "classDate": "2024-06-24",
  "isPresent": true
}
```

### Get Attendance Summary
**GET** `/attendance/summary`

### Get Attendance by Subject
**GET** `/attendance/{subjectId}`

## Goal Endpoints

### Create Goal
**POST** `/goals`

```json
{
  "goalTitle": "Complete 80% assignments",
  "targetValue": 80,
  "targetDate": "2024-12-31"
}
```

### Get All Goals
**GET** `/goals?status=IN_PROGRESS`

### Update Goal Progress
**PATCH** `/goals/{id}/progress`

### Delete Goal
**DELETE** `/goals/{id}`

## Pomodoro Endpoints

### Start Session
**POST** `/pomodoro/sessions`

```json
{
  "subjectId": 1,
  "sessionDate": "2024-06-24",
  "studyDurationMinutes": 25
}
```

### Get Sessions
**GET** `/pomodoro/sessions?date=2024-06-24`

### Get Statistics
**GET** `/pomodoro/statistics?period=week`

## Analytics Endpoints

### Dashboard
**GET** `/analytics/dashboard`

**Response:**
```json
{
  "success": true,
  "data": {
    "todaysTasks": 5,
    "upcomingAssignments": 3,
    "upcomingExams": 2,
    "averageAttendance": 88.5,
    "goalProgress": 65
  }
}
```

## Error Responses

### 400 Bad Request
```json
{
  "success": false,
  "message": "Validation failed"
}
```

### 401 Unauthorized
```json
{
  "success": false,
  "message": "Unauthorized. Please login."
}
```

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource not found"
}
```

### 500 Internal Server Error
```json
{
  "success": false,
  "message": "An error occurred"
}
```
