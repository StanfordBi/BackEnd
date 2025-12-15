# University Registration System - Project Structure

## Project Overview

Successfully restructured the Spring Boot project from a basic demo to a comprehensive university registration system following the requested architecture.

## Package Structure

```
com.university.registration
├── config/                          # Configuration Classes
│   ├── SecurityConfig.java          # JWT & Security Configuration
│   ├── CorsConfig.java              # Cross-Origin Resource Sharing
│   └── SwaggerConfig.java           # OpenAPI Documentation
├── common/                          # Shared Components
│   ├── constants/                   # Application Constants
│   │   ├── Role.java               # User Role Enumeration
│   │   ├── Status.java             # Entity Status Enumeration
│   │   └── ApiConstants.java       # API & JWT Constants
│   ├── exception/                   # Custom Exception Handling
│   │   ├── ResourceNotFoundException.java
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   ├── dto/                        # Common Data Transfer Objects
│   │   ├── ApiResponse.java        # Standard API Response Wrapper
│   │   └── PageResponse.java       # Paginated Response Wrapper
│   └── utils/                      # Utility Classes
│       ├── DateUtils.java          # Date/Time Utilities
│       └── FileUtils.java          # File Handling Utilities
├── security/                       # Security & Authentication
│   ├── JwtTokenProvider.java       # JWT Token Management
│   ├── JwtAuthenticationFilter.java # JWT Filter
│   ├── CustomUserDetailsService.java # User Authentication Service
│   └── UserPrincipal.java          # Security Principal
├── module/                         # Business Logic Modules
│   ├── auth/                       # Authentication Module
│   │   └── controller/
│   │       └── AuthController.java # Login & Authentication APIs
│   ├── users/                      # User Management Module
│   │   ├── entity/
│   │   │   ├── User.java           # Base User Entity
│   │   │   ├── Student.java        # Student Profile Entity
│   │   │   └── Teacher.java        # Teacher Profile Entity
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   ├── StudentRepository.java
│   │   │   └── TeacherRepository.java
│   │   ├── service/
│   │   │   └── UserService.java    # User Management Interface
│   │   └── controller/
│   │       └── UserController.java # User Management APIs
│   ├── courses/                    # Course Management Module
│   │   ├── entity/
│   │   │   ├── Course.java         # Course Information Entity
│   │   │   ├── CourseOffering.java # Course Offering (Semester Instance)
│   │   │   └── Schedule.java       # Class Schedule Entity
│   │   └── repository/
│   │       ├── CourseRepository.java
│   │       ├── CourseOfferingRepository.java
│   │       └── ScheduleRepository.java
│   └── registration/               # Registration Management (Core Module)
│       ├── entity/
│       │   ├── RegistrationRequest.java # Course Registration Request
│       │   └── Enrollment.java     # Approved Enrollment Entity
│       ├── repository/
│       │   ├── RegistrationRequestRepository.java
│       │   └── EnrollmentRepository.java
│       ├── service/
│       │   ├── RegistrationService.java # Registration Business Logic Interface
│       │   └── impl/
│       │       └── RegistrationServiceImpl.java # Core Registration Logic
│       └── controller/
│           └── RegistrationController.java # Registration APIs
└── UniversityApplication.java       # Main Application Class
```

## Key Features Implemented

### 1. **Modular Architecture**
- Separated concerns into distinct modules (users, courses, registration)
- Each module follows MVC pattern with entities, repositories, services, and controllers

### 2. **Security & Authentication**
- JWT-based authentication system
- Role-based access control (ADMIN, STUDENT, TEACHER, STAFF)
- Security configurations for API endpoints

### 3. **Core Business Logic**
- **Registration Service**: Handles course registration requests with approval workflow
- **Schedule Conflict Detection**: Prevents time conflicts when enrolling in courses
- **Capacity Management**: Ensures course capacity limits are respected
- **GPA Calculation**: Automatic student GPA computation

### 4. **Data Management**
- JPA/Hibernate entities with proper relationships
- Repository pattern with custom query methods
- Database schema auto-generation with MySQL support

### 5. **API Documentation**
- Swagger/OpenAPI integration for API documentation
- Standardized response formats using ApiResponse wrapper
- Pagination support for list endpoints

### 6. **Exception Handling**
- Global exception handler for consistent error responses
- Custom business exceptions for domain-specific errors
- Validation support with detailed error messages

## API Endpoints Structure

### Authentication (`/api/v1/auth`)
- `POST /login` - User authentication

### User Management (`/api/v1/users`)
- `GET /{id}` - Get user by ID
- `POST /` - Create new user
- `PUT /{id}` - Update user
- `DELETE /{id}` - Delete user

### Registration Management (`/api/v1/registrations`)
- `POST /requests` - Create registration request
- `POST /requests/{id}/approve` - Approve registration
- `POST /requests/{id}/reject` - Reject registration
- `GET /requests/pending` - Get pending requests
- `GET /students/{id}/enrollments` - Get student enrollments
- `DELETE /students/{id}/enrollments/{courseId}` - Withdraw from course

## Technologies Used

- **Spring Boot 3.4.12** - Main framework
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Data persistence
- **MySQL** - Database
- **JWT (jjwt 0.12.3)** - Token-based authentication
- **Lombok** - Code generation
- **MapStruct** - DTO mapping
- **Swagger/OpenAPI** - API documentation
- **Maven** - Build tool

## Database Schema

The system creates the following main tables:
- `users` - Base user information with roles
- `students` - Student-specific profile data
- `teachers` - Teacher-specific profile data
- `courses` - Course catalog
- `course_offerings` - Course instances per semester
- `schedules` - Class time schedules
- `registration_requests` - Course registration requests
- `enrollments` - Approved course enrollments

## Project Status

✅ **Compilation**: Successful compilation with all dependencies resolved
✅ **Database Integration**: MySQL connectivity and schema generation
✅ **Security**: JWT authentication and role-based access control
✅ **Core Logic**: Registration workflow with business rules
✅ **API Structure**: RESTful endpoints with proper documentation
✅ **Exception Handling**: Global error management
✅ **Testing**: Basic integration test structure

The university registration system is now ready for development and can be extended with additional features as needed.
