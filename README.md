# 🎓 University Management System API

This project is a back-end RESTful API designed to manage essential university resources, including **Students**, **Lecturers**, **Classes**, **Courses**, and **Departments**.

---

## 🚀 Technologies & Frameworks

This application is built using modern Java and the Spring ecosystem, following best practices for API development.

| Category | Technology / Framework | Purpose |
| :--- | :--- | :--- |
| **Core** | **Java 17+** | Programming Language |
| **Framework** | **Spring Boot 3** | Application foundation and auto-configuration |
| **Web Layer** | **Spring Web MVC** | Building RESTful endpoints |
| **Persistence** | **Spring Data JPA** | Data access and repository management |
| **Database** | **H2 or PostgreSQL** | In-memory (H2 for testing) or external relational database |
| **Mapping** | **MapStruct** | Fast, type-safe mapping between DTOs and Entities |
| **Utility** | **Lombok** | Boilerplate code reduction (e.g., getters, setters, constructors) |
| **Documentation** | **Springdoc-OpenAPI** | Automated API documentation and interactive Swagger UI |
| **Validation** | **Jakarta Bean Validation** | Data validation on DTOs (e.g., `@Valid`, `@NotNull`) |
| **Build Tool** | **Maven** | Dependency management and build automation |

---

## 📦 Project Structure

The API adheres to a standard layered architecture:

* **`...Controller`**: Handles incoming HTTP requests and routes them to the service layer. Annotated with Swagger (`@Tag`, `@Operation`).
* **`...Service`**: Contains the main business logic (e.g., generating emails, checking email uniqueness, setting relationships).
* **`...Repository`**: Interfaces for data persistence using Spring Data JPA.
* **`...Entity`**: JPA objects representing the database tables.
* **`...Request`/`...Response` (DTOs)**: Data Transfer Objects used for communication with the client.
* **`...Mapper`**: MapStruct interfaces for converting between DTOs and Entities.

---

## 🛠️ Setup and Running the Application

Follow these steps to get a local copy of the project up and running.

### Prerequisites

* **Java Development Kit (JDK) 17 or newer**
* **Maven** (version 3.6+)
* **Git**

### 1. Clone the Repository

Clone the project source code to your local machine:

```bash
git clone <repository_url>
cd university-management-system


2. Configure the Database

This project is configured to use an H2 in-memory database by default for ease of testing. If you wish to use a persistent database (e.g., PostgreSQL or MySQL), you must update the connection details in the src/main/resources/application.properties file:


# Example PostgreSQL configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/universitydb
spring.datasource.username=your_user
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update


3. Build the Project
Use Maven to clean and package the application into an executable JAR file:
mvn clean install

4. Run the Application
You can run the application directly from the command line using the generated JAR file:
java -jar target/university-management-system-0.0.1-SNAPSHOT.jar

The application will start, typically running on port 8090.


💡 Accessing the API Documentation
Once the application is running, the interactive API documentation is available via Swagger UI:

Resource,URL
Swagger UI,http://localhost:8090/swagger-ui/index.html
OpenAPI Spec (JSON),http://localhost:8090/v3/api-docs

You can use the Swagger UI to test all documented endpoints for Students, Lecturers, Classes, Courses, and Departments.



🎯 Key Endpoints
All endpoints are accessible under the base path /api/.
Resource,Base Path,Example Endpoint,Function
Students,/api/students,POST /api/students,Create a new student
Lecturers,/api/lecturers,GET /api/lecturers/{id},Retrieve lecturer details
Classes,/api/classes,PUT /api/classes/{id},Update class details
Courses,/api/courses,DELETE /api/courses/{id},Delete a course
Departments,/api/departments,GET /api/departments,Retrieve all departments


### How to Copy:

1.  **Click and Drag:** Use your mouse to click at the start of the text (`# 🎓 University Management System API`) and drag all the way to the end (`| Retrieve all departments |`).
2.  **Copy:**
    * **Windows/Linux:** Press `Ctrl + C`
    * **Mac:** Press `Cmd + C`
3.  **Paste:** Open your `README.md` file in your editor and press `Ctrl + V` (Windows/Linux) or `Cmd + V` (Mac).

Once you've done that, the final step would be to replace `<repository_url>` with the actual URL of your Git repository.