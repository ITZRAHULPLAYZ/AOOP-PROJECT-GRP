
<div align="center">

# 🛒 ShopSphere

### E-Commerce and Inventory Management System

*An integrated multi-vendor marketplace with intelligent inventory management.*

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)

**Advanced Object Oriented Programming — 25CS2205E**

KLH (Deemed to be University), Hyderabad

Y25 | 2026–2027 | Trimester 4 | Section 4 | Team 5

</div>

---

## 📑 Table of Contents

- [Project Overview](#-project-overview)
- [Core Objectives](#-core-objectives)
- [Key Features](#-key-features)
- [Technology Stack](#-technology-stack)
- [System Architecture](#-system-architecture)
- [System Modules](#-system-modules)
- [Object-Oriented Programming](#-object-oriented-programming)
- [Team Members](#-team-members)
- [Academic Information](#-academic-information)
- [Project Outcome](#-project-outcome)

---

## 📌 Project Overview

**ShopSphere** is a centralized E-Commerce and Inventory Management 
System designed to simplify online retail operations by integrating 
product sales, order processing, and inventory management into a 
unified platform.

The system functions as a multi-vendor marketplace, allowing customers 
to purchase products while enabling sellers to independently manage 
their product listings, orders, and inventory across multiple warehouses.

ShopSphere aims to maintain synchronized inventory levels, prevent 
overselling through stock reservation, and streamline retail operations 
through automated inventory updates and efficient order management.

---

## 🎯 Core Objectives

- Develop a centralized multi-vendor e-commerce platform.
- Maintain synchronized inventory across multiple warehouses.
- Prevent overselling through stock reservation mechanisms.
- Identify low-stock products and support timely restocking.
- Streamline payment processing and order management.
- Reduce manual intervention through inventory automation.
- Build a scalable, maintainable, and reliable software system.

---

## ✨ Key Features

| Feature | Description |
| :--- | :--- |
| 🛍️ Multi-Vendor Marketplace | Independent product listings and seller operations |
| 📦 Inventory Management | Synchronized stock tracking across warehouses |
| 🔒 Stock Reservation | Prevents overselling during order processing |
| 📉 Low-Stock Alerts | Identifies products requiring restocking |
| 🚚 Order Tracking | End-to-end order lifecycle management |
| 💳 Payment Processing | Integrated payment processing |
| 🔄 Returns Management | Product return and inventory update handling |
| 📊 Sales Analytics | Sales and inventory performance insights |
| ⚙️ Automation | Automated stock updates and reduced manual operations |

---

## 🛠 Technology Stack

### Frontend

![React](https://img.shields.io/badge/React-20232A?style=flat-square&logo=react&logoColor=61DAFB)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=flat-square&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=flat-square&logo=css3&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)

### Backend

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)

### Database

![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)

### Development Tools

![VS Code](https://img.shields.io/badge/VS_Code-007ACC?style=flat-square&logo=visualstudiocode&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=flat-square&logo=postman&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=flat-square&logo=github&logoColor=white)

| Category | Technologies |
| :--- | :--- |
| Frontend | React.js, HTML5, CSS3, JavaScript |
| Backend | Java, Spring Boot |
| Database | MySQL |
| API Communication | REST APIs |
| IDE | Visual Studio Code |
| API Testing | Postman |
| Version Control | Git and GitHub |

---

## 🏗 System Architecture

ShopSphere follows a layered full-stack architecture that separates 
the presentation, business logic, and data persistence layers.

```mermaid
flowchart TD
    A[Customers] --> C[React.js Frontend]
    B[Sellers] --> C

    C <-->|REST APIs| D[Spring Boot Backend]

    D --> E[Product Management]
    D --> F[Order Management]
    D --> G[Inventory Management]
    D --> H[Payment Management]
    D --> I[Returns and Analytics]

    E --> J[(MySQL Database)]
    F --> J
    G --> J
    H --> J
    I --> J
```

| Layer | Responsibility |
| :--- | :--- |
| Presentation Layer | Customer and seller user interfaces |
| API Layer | RESTful frontend-backend communication |
| Business Logic Layer | Authentication, orders, payments and inventory |
| Persistence Layer | Database storage and retrieval |

---

## 🧩 System Modules

### 01 — Customer Management

- Customer registration and authentication
- Product browsing
- Order placement
- Order tracking
- Return requests

### 02 — Seller Management

- Product listing management
- Product information updates
- Seller inventory management
- Order management

### 03 — Inventory Management

- Multi-warehouse inventory tracking
- Stock reservation
- Automated inventory updates
- Low-stock identification
- Restocking support

### 04 — Order Management

- Order creation
- Order processing
- Order status tracking
- Order completion

### 05 — Payment Management

- Payment processing
- Transaction management
- Payment status tracking

### 06 — Returns and Analytics

- Product return management
- Inventory restoration
- Sales analytics
- Inventory performance insights

---

## ☕ Object-Oriented Programming

The proposed system applies advanced object-oriented programming 
principles to improve software maintainability, modularity, 
reusability, and extensibility.

| OOP Concept | Proposed Application |
| :--- | :--- |
| Encapsulation | Protecting customer, product and inventory data |
| Abstraction | Abstracting payment and inventory operations |
| Inheritance | Extending common user and product classes |
| Polymorphism | Supporting multiple payment implementations |
| Interfaces | Defining contracts between system components |
| Composition | Building relationships between orders, products and payments |
| SOLID Principles | Maintaining modular and loosely coupled components |

---

## 👥 Team Members

**Section 4 — Team 5**

| S.No. | Roll Number | Name |
| :---: | :---: | :--- |
| 01 | `2520030508` | Jithin |
| 02 | `2520030305` | Rahul |
| 03 | `2520030466` | G. Cheran Tej Reddy |
| 04 | `2520030422` | Charan Tej Reddy |

---

## 🎓 Academic Information

| Parameter | Details |
| :--- | :--- |
| Institution | KLH (Deemed to be University), Hyderabad |
| Course | Advanced Object Oriented Programming |
| Course Code | `25CS2205E` |
| Batch | Y25 |
| Academic Year | 2026–2027 |
| Trimester | 4 |
| Section | 4 |
| Team | 5 |
| Project Title | ShopSphere – E-Commerce and Inventory Management System |

---

## 🚀 Project Outcome

ShopSphere aims to deliver a scalable, reliable, and user-friendly 
e-commerce ecosystem that seamlessly integrates online shopping, 
multi-vendor operations, automated inventory management, and 
warehouse coordination.

By leveraging advanced object-oriented programming principles and 
modern full-stack technologies, the system aims to improve stock 
accuracy, reduce manual effort, and enhance overall retail efficiency.

---

<div align="center">

### ShopSphere

**Connecting Commerce. Simplifying Inventory.**

Developed by Team 5 | Section 4

KLH University, Hyderabad · 2026–2027

⭐ Star this repository if you find the project interesting!

</div>
