# Online Book Store

A comprehensive, full-stack Online Book Store web application built with Java, Spring Boot, MySQL, Thymeleaf, and Bootstrap 5. This project is ideal for an MCA final-year project or a Java Full Stack developer portfolio.

## Tech Stack
- **Backend:** Java 21, Spring Boot 3, Spring MVC, Spring Data JPA, Spring Security
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, Bootstrap 5, Thymeleaf, JavaScript
- **Build Tool:** Maven

## Features
### Public/User Features
- **Authentication:** User Registration, Login, and Logout (BCrypt password encryption).
- **Browsing:** View latest books, search by title/author, filter by category.
- **Shopping Cart:** Add books to cart, update quantities, remove items.
- **Checkout:** Place orders with shipping details.
- **Profile:** View order history and statuses.

### Admin Features (Role-Based Access)
- **Dashboard:** Overview of total books, categories, orders, and users.
- **Book Management:** Add, edit, delete books with cover image uploads.
- **Category Management:** Create and manage book categories.
- **Order Management:** View all user orders and update their statuses (e.g., PENDING, SHIPPED, DELIVERED).

## Screenshots
*(Add your screenshots here)*
- `[Home Page]`
- `[Book Details Page]`
- `[Shopping Cart]`
- `[Admin Dashboard]`

## Installation & Setup

1. **Clone the Repository** (or download the source code).
2. **Database Setup:**
   - Ensure MySQL is installed and running on `localhost:3306`.
   - The application is configured to create the database automatically if it doesn't exist (`bookstore_db`).
   - Open `src/main/resources/application.properties` and verify your MySQL `username` and `password`. The defaults are set to `root` / `root`.
3. **Run the Application:**
   - Open a terminal in the project root directory.
   - Run the application using Maven:
     ```bash
     mvn spring-boot:run
     ```
   - Alternatively, import the project into your IDE (IntelliJ, Eclipse, VS Code) and run `OnlineBookStoreApplication.java`.
4. **Access the Application:**
   - Open your browser and navigate to: `http://localhost:8080`
5. **Initial Data Setup:**
   - The application will automatically create the tables when run for the first time.
   - To populate the database with an Admin user and sample data, you can run the SQL statements found in `database.sql` directly in your MySQL client.
   - **Default Admin Login** (if inserted via `database.sql`): 
     - Email: `admin@bookstore.com`
     - Password: `admin123`

## Project Architecture
This project follows a standard Layered Architecture:
- **Controller Layer (`com.bookstore.controller`):** Handles incoming HTTP requests, maps them to services, and returns views (Thymeleaf templates).
- **Service Layer (`com.bookstore.service`):** Contains the core business logic. Interfaces define the contract, and implementation classes execute the logic.
- **Repository Layer (`com.bookstore.repository`):** Spring Data JPA interfaces that abstract database interactions.
- **Entity Layer (`com.bookstore.entity`):** JPA Entity classes representing database tables.
- **Security (`com.bookstore.security` & `com.bookstore.config`):** Configuration for authentication and authorization using Spring Security.

## Contact
Developed as a showcase project for an MCA Final Year submission.
