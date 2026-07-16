# 📦 Order Management System

A full-stack Order Management System built using Spring Boot and React.

## 🚀 Features

- Create Order
- Update Order
- Delete Order
- Get Order by ID
- Get All Orders
- Pagination
- Sorting
- Search by Status
- Search by Customer Email
- Search by Product
- Dynamic Search using JPA Specifications
- Swagger API Documentation
- SQL Server Integration

---

## 🛠️ Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- SQL Server
- Maven
- Lombok
- Swagger (OpenAPI)

### Frontend

- React
- Axios
- Bootstrap (Coming Soon)

---

## 📂 Project Structure

order-management-system

├── backend

│ └── order-service

└── frontend

---

## 🏗️ Architecture

Client (React/Postman)

↓

Controller

↓

Service

↓

Mapper

↓

Repository

↓

Hibernate (JPA)

↓

SQL Server

---

## 📖 API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /api/orders | Create Order |
| GET | /api/orders | Get All Orders |
| GET | /api/orders/{id} | Get Order By ID |
| PUT | /api/orders/{id} | Update Order |
| DELETE | /api/orders/{id} | Delete Order |
| GET | /api/orders/search | Dynamic Search |

---

## 🔍 Search Examples

```
GET /api/orders/search?status=PENDING

GET /api/orders/search?customerEmail=test@gmail.com

GET /api/orders/search?productName=laptop

GET /api/orders/search?status=PENDING&productName=laptop&page=0&size=5
```

---

## 📸 Swagger

```
http://localhost:8080/swagger-ui/index.html
```

---

## ▶️ Run Backend

```bash
mvn spring-boot:run
```

---

## 👨‍💻 Author

Karthik