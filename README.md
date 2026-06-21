Create database in MySQL Workbench:

```sql
CREATE DATABASE student_management_db;
```

Update your MySQL password in:

```text
src/main/resources/application.properties
```

Change this line:

```properties
spring.datasource.password=your_mysql_password
```

Commands:

```bash
mvn clean install
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

Swagger URL:

```text
http://localhost:8080/swagger-ui.html
```

MySQL JDBC URL:

```text
jdbc:mysql://localhost:3306/student_management_db
```

## Admin Credentials

```text
username: admin
password: admin123
```

Admin APIs are protected with HTTP Basic Authentication. Use the same username and password in Postman Authorization type `Basic Auth`.

## API Endpoints

### Authentication

```text
POST /api/auth/admin/login
POST /api/auth/student/validate
```

### Admin Operations

```text
POST /api/admin/students
POST /api/admin/courses
POST /api/admin/students/{studentId}/courses/{courseId}
GET  /api/admin/students/search?name={name}
GET  /api/admin/courses/{courseId}/students
```

### Student Operations

```text
PUT    /api/student/{studentCode}/profile?dateOfBirth=yyyy-MM-dd
GET    /api/student/{studentCode}/courses?dateOfBirth=yyyy-MM-dd
GET    /api/student/courses/search/by-name?query={courseName}
GET    /api/student/courses/search/by-topic?topic={topic}
DELETE /api/student/{studentCode}/courses/{courseId}?dateOfBirth=yyyy-MM-dd
```

## Sample Requests

### Admin Login

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Student Admission

```json
{
  "name": "Asha Verma",
  "dateOfBirth": "2002-05-10",
  "gender": "FEMALE",
  "studentCode": "STU001",
  "addresses": [
    {
      "type": "PERMANENT",
      "line1": "House 12",
      "line2": "MG Road",
      "city": "Bengaluru",
      "state": "Karnataka",
      "postalCode": "560001"
    }
  ]
}
```

### Course Upload

```json
{
  "courseName": "Java Backend Development",
  "description": "Backend development using Java and Spring Boot",
  "courseType": "ONLINE",
  "duration": "12 weeks",
  "topics": ["Java", "Spring Boot", "JPA", "REST API"]
}
```

### Student Validation

```json
{
  "studentCode": "STU001",
  "dateOfBirth": "2002-05-10"
}
```

### Student Profile Update

```json
{
  "email": "asha@example.com",
  "mobileNumber": "9876543210",
  "fatherName": "Raj Verma",
  "motherName": "Neeta Verma",
  "addresses": [
    {
      "type": "CURRENT",
      "line1": "Apartment 44",
      "line2": "Indiranagar",
      "city": "Bengaluru",
      "state": "Karnataka",
      "postalCode": "560038"
    }
  ]
}
```

## Run Tests

```bash
mvn test
```
