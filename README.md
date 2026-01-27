# Library Management System - README

This README provides **project details** and **step-by-step setup/run instructions** for the Library Management System.

---

## Project Overview
The Library Management System is a Spring Boot + Thymeleaf web application designed to manage books, members, loans, returns, and fines efficiently. It includes features like:
- Login & Authentication (with password encryption)
- Book CRUD operations (search, filter, add, update, delete)
- Member registration (email + random password generation)
- Issue/Return books with late fine calculation
- Return book report with filters
- Dashboard with last 7 days fine bar chart
- Validation (mobile number, duplicate email, required fields)
- Flash messages for success/error
- Auditing (created/update tracking)

---

## Tech Stack
- **Backend:** Spring Boot, Spring Data MongoDb, Spring Security, JavaMailSender,
- **Frontend:** Thymeleaf, Bootstrap, Chart.js
- **Database:** NoSQL (MongoDb)
- **Build Tool:** Maven
- **Java Version:** 17+

---

## Project Structure
```
bd.seu.edu.lms
├── controller       # Web controllers (LoginController, BookController, etc.)
├── audit            # Auditing (created/update tracking)
├── service          # Business logic (BookService, MemberService, LoanService)
├── repository       # Spring Data Mongo repositories
├── model            # MongoDb entities (Book, Member, Loan, Fine)
├── dto              # Data Transfer Objects for form submissions
├── config           # Security, mail, auditing configuration
├── templates        # Thymeleaf HTML templates
└── static           # CSS, JS, images
```

---

## Prerequisites
- **Java 17+** installed (`java -version`)
- **Maven** installed (`mvn -version`)
- **MongoDb** remote DB connection
- **Mail Server** credentials (SMTP) configured in `application.properties`

---

## Setup Instructions

### 1. Open Project
Open the project folder `lms.bd.seu.edu` in your IDE (STS, IntelliJ, VS Code) or terminal.

### 2. Configure Database
Edit `src/main/resources/application.properties`:
```properties
spring.data.mongodb.uri=mongodb+srv://subata:soo1206@advance-java.nyz8jym.mongodb.net/lms_db?retryWrites=true&w=majority&appName=Advance-java


# Email SMTP configuration
pring.mail.host=sandbox.smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=61212782fa42d2
spring.mail.password=14a4a3b9c24964
spring.mail.protocol=smtp
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

### 3. Build Project
```bash
mvn clean install
```

### 4. Run Application
```bash
mvn spring-boot:run
```
Application will start on: [http://localhost:8080](http://localhost:8080)

### 5. Access Application
- **Login Page:** `/login`
- **register Page:** `/register`
- **Home Page:** `/home`
- **Dashboard:** `/dashboard`
- **Books:** `/books`
- **Members:** `/members`
- **Issue Book:** `/issueBook`
- **Reports:** `/reports`

---

## Running Tests
```bash
mvn test
```
This will run unit & integration tests (if present).

---


## Deployment
- Package as a JAR:
```bash
mvn clean package
java -jar target/lms-0.0.1-SNAPSHOT.jar
```
- Deploy on server (Tomcat).

---

## Contributors
- **Najmun Nahar Subata** - Developer & Maintainer

---

## License
This project is licensed under the  **MIT License**.
