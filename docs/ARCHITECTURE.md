# Architecture Guide

## Backend Architecture (3-Tier)

1. **Controller Layer** - REST API endpoints
   - Handle HTTP requests
   - Validate input
   - Call service methods

2. **Service Layer** - Business Logic
   - Execute business rules
   - Process data
   - Call repositories

3. **Repository Layer** - Data Access
   - CRUD operations
   - Custom queries
   - Database interactions

4. **Entity Layer** - Data Models
   - JPA entities
   - Database table mapping

## Frontend Architecture (MVVM)

1. **View Layer** - UI
   - Activities & Fragments
   - XML Layouts
   - RecyclerView Adapters

2. **ViewModel Layer** - State
   - LiveData
   - State management
   - Business logic

3. **Repository Layer** - Data
   - API calls
   - Local database
   - Data caching

4. **Data Layer**
   - Retrofit API client
   - Room database
   - SharedPreferences

## Design Patterns

- **Repository Pattern** - Abstract data access
- **Singleton Pattern** - Single instances
- **Observer Pattern** - LiveData
- **Dependency Injection** - Loose coupling
- **Factory Pattern** - Object creation

## Security

- JWT Authentication
- BCrypt Password Hashing
- CORS Configuration
- Input Validation
- SQL Injection Prevention
- Rate Limiting
- Secure Token Storage
