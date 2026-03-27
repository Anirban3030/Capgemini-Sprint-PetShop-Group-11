#  Pet Shop Application

A **full-stack Java application** with separate **Backend (Spring Boot REST API)** and **Frontend (Thymeleaf UI)**.  
The backend manages the **MySQL database**, while the frontend consumes APIs to render dynamic web pages.

---

##  Tech Stack

- **Backend:** Spring Boot  
- **Frontend:** Thymeleaf (Spring MVC)  
- **Database:** MySQL  
- **Build Tool:** Maven  
- **Language:** Java  

---

##  Project Structure

```

petshop/
│── backend/    → REST API + Database logic
│── frontend/   → UI using Thymeleaf

````

---

##  Prerequisites

- Java 17+  
- Maven  
- MySQL (running on port **3306**)  
- VS Code + Extension Pack for Java  

---

##  1. Open Project in VS Code

1. Open **VS Code**
2. Go to **File → Open Folder**
3. Select the `petshop` root folder
4. Install **Extension Pack for Java**
5. Allow VS Code to **auto-import Java project**

---

##  2. Database Initialization

Ensure MySQL is running.

###  Default Credentials:
- Username: `root`  
- Password: `pass123`  

### Run the following commands:

```bash
mysql -u root -ppass123 -e "DROP DATABASE IF EXISTS petshop; CREATE DATABASE petshop;"
mysql -u root -ppass123 petshop < database_1.sql
mysql -u root -ppass123 petshop < database_2.sql
mysql -u root -ppass123 petshop < database_3.sql
````

 This will:

* Create database `petshop`
* Load all tables + data

---

## ⚙️ 3. Run Backend (Port: 8082)

```bash
cd backend
mvn spring-boot:run
```

 Backend starts when you see:

```
Started BackendApplication
```

---

##  4. Run Frontend (Port: 8081)

Open a **new terminal**:

```bash
cd frontend
mvn spring-boot:run
```

---

##  5. Access Application

Open browser:

```
http://localhost:8081/
```

---

##  How It Works

* Frontend (Thymeleaf) → Sends request
* Backend (Spring Boot) → Processes logic
* MySQL → Stores data
* Response → Rendered in UI

---

##  Features

*  Pet Management
*  Category Management
*  Vaccination Tracking
*  Grooming Services
*  Customer Management
*  Transactions Handling
*  Complex Relationships (Many-to-Many)

---

##  Testing

```bash
mvn test
```

* JUnit → Unit testing
* Mockito → Mocking

---

##  Key Concepts Used

* REST APIs
* MVC Architecture
* DTO Pattern
* Dependency Injection
* JPA Relationships
* Exception Handling

---




