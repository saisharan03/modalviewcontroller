# Employee Management System

A REST API built with Spring Boot and MySQL.

## Tech Stack
- Java 25
- Spring Boot 4.0.3
- MySQL
- Hibernate / JPA
- Lombok

## APIs
| Method | URL | Description |
|--------|-----|-------------|
| POST   | /employee | Create employee |
| GET    | /employee | Get all employees |
| GET    | /employee/{id} | Get employee by ID |
| PUT    | /employee | Update employee |
| DELETE | /employee/{id} | Delete employee |

## How to Run
1. Clone the repository
2. Create MySQL database: `CREATE DATABASE employeedb;`
3. Update `application.properties` with your MySQL username and password
4. Run the application
5. Test with Postman on `http://localhost:8080`
