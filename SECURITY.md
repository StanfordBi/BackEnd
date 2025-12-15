# Environment Variables Setup Guide

## Required Environment Variables

Set these environment variables before running the application:

### Database Configuration
```bash
export DB_URL="jdbc:mysql://localhost:3306/UniversityDB?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
export DB_USERNAME="your_database_username"
export DB_PASSWORD="your_database_password"
```

### JWT Configuration
```bash
export JWT_SECRET="your-super-secret-jwt-key-minimum-64-characters-for-security"
export JWT_EXPIRATION="86400000"  # 24 hours in milliseconds
```

## Alternative: Local Configuration File

Create `src/main/resources/application-local.properties` with your actual values:

```properties
# Database Configuration
spring.datasource.username=root
spring.datasource.password=your_actual_password

# JWT Configuration
app.jwt.secret=your-actual-jwt-secret-key
```

Then run the application with the local profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

## Security Notes

- Never commit passwords or secret keys to version control
- Use strong, randomly generated JWT secret keys
- Consider using Spring Cloud Config or external secret management in production
- The JWT secret should be at least 64 characters long for HS512 algorithm
