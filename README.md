# Hướng dẫn Setup Project - University Registration System

## 🚀 Cách Setup Project

### Bước 1: Clone Repository
```bash
git clone https://github.com/StanfordBi/BackEnd.git
cd BackEnd
```

### Bước 2: Setup Cấu hình Database & Security

Bạn có 2 cách để cấu hình:

#### **Cách 1: Sử dụng Environment Variables (Khuyên dùng)**
```bash
# Thiết lập biến môi trường
export DB_USERNAME="root"
export DB_PASSWORD="your_actual_password"
export JWT_SECRET="your-super-long-secret-key-at-least-64-characters-for-security"

# Chạy ứng dụng
mvn spring-boot:run
```

#### **Cách 2: Tạo file cấu hình local**
```bash
# Copy template thành file local
cp src/main/resources/application.properties.template src/main/resources/application-local.properties

# Sửa file application-local.properties với thông tin thật của bạn
# Thay đổi:
# - YOUR_DB_USERNAME → root (hoặc username thật của bạn)
# - YOUR_DB_PASSWORD → password thật của database
# - YOUR_JWT_SECRET_KEY → secret key dài ít nhất 64 ký tự

# Chạy với profile local
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

### Bước 3: Tạo Database
```sql
CREATE DATABASE UniversityDB;
USE UniversityDB;
```

### Bước 4: Chạy ứng dụng
```bash
mvn clean install
mvn spring-boot:run
```

## 📁 **Các file cấu hình quan trọng:**

| File | Mục đích | Commit vào Git? |
|------|----------|-----------------|
| `application.properties` | Cấu hình chính với environment variables | ✅ Có |
| `application.properties.template` | Template/mẫu để setup | ✅ Có |
| `application-local.properties` | Cấu hình local với thông tin thật | ❌ Không (đã loại trừ trong .gitignore) |

## 🔒 **Lưu ý Bảo mật:**

- ❌ **KHÔNG BAO GIỜ** commit password, secret key thật vào Git
- ✅ Luôn dùng environment variables hoặc file local
- ✅ File `application-local.properties` sẽ tự động bị ignore bởi Git
- ✅ Sử dụng JWT secret key dài ít nhất 64 ký tự

## 🌐 **Truy cập ứng dụng:**

- **API Documentation (Swagger)**: http://localhost:8080/swagger-ui.html
- **API Docs JSON**: http://localhost:8080/v3/api-docs
- **Application**: http://localhost:8080

## 🛠 **Các lệnh hữu ích:**

```bash
# Build project
mvn clean compile

# Run tests
mvn test

# Package thành JAR
mvn clean package

# Chạy với profile khác
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
