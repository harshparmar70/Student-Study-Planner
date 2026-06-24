# Database Schema - Student Study Planner

## Tables

### users
- id (BIGINT PRIMARY KEY)
- username (VARCHAR UNIQUE)
- email (VARCHAR UNIQUE)
- password (VARCHAR)
- first_name, last_name (VARCHAR)
- is_active (BOOLEAN)
- created_at, updated_at (TIMESTAMP)

### subjects
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_name (VARCHAR)
- subject_code (VARCHAR)
- color_code (VARCHAR)
- created_at, updated_at (TIMESTAMP)

### study_tasks
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_id (BIGINT FK)
- task_title (VARCHAR)
- task_date (DATE)
- priority (ENUM)
- is_completed (BOOLEAN)
- created_at, updated_at (TIMESTAMP)

### assignments
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_id (BIGINT FK)
- assignment_title (VARCHAR)
- due_date (DATE)
- status (ENUM)
- marks_obtained, total_marks (INT)
- created_at, updated_at (TIMESTAMP)

### exams
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_id (BIGINT FK)
- exam_title (VARCHAR)
- exam_date (DATE)
- exam_type (ENUM)
- total_marks, marks_obtained (INT)
- created_at, updated_at (TIMESTAMP)

### attendance
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_id (BIGINT FK)
- class_date (DATE)
- is_present (BOOLEAN)
- created_at, updated_at (TIMESTAMP)

### goals
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- goal_title (VARCHAR)
- target_value (DECIMAL)
- current_progress (DECIMAL)
- goal_status (ENUM)
- target_date (DATE)
- created_at, updated_at (TIMESTAMP)

### pomodoro_sessions
- id (BIGINT PRIMARY KEY)
- user_id (BIGINT FK)
- subject_id (BIGINT FK)
- session_date (DATE)
- study_duration_minutes (INT)
- session_type (ENUM)
- is_completed (BOOLEAN)
- created_at, updated_at (TIMESTAMP)
