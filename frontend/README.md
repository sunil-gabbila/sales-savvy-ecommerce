🛒 Sales Savvy E-Commerce Platform

«A full-stack e-commerce application designed to provide a seamless online shopping experience with customer management, product management, shopping cart, secure authentication, online payments, order processing, and administrative reporting.»

"Java" (https://img.shields.io/badge/Java-17-orange)
"Spring Boot" (https://img.shields.io/badge/Spring%20Boot-Backend-brightgreen)
"React" (https://img.shields.io/badge/React-19-blue)
"MySQL" (https://img.shields.io/badge/MySQL-8.0-blue)
"Docker" (https://img.shields.io/badge/Docker-Containerized-blue)
"Razorpay" (https://img.shields.io/badge/Payment-Razorpay-2965f1)

---

📌 Table of Contents

1. "Project Overview" (#-project-overview)
2. "Problem Statement" (#-problem-statement)
3. "Key Features" (#-key-features)
4. "Application Modules" (#-application-modules)
5. "Screenshots" (#-screenshots)
6. "Technology Stack" (#-technology-stack)
7. "System Architecture" (#-system-architecture)
8. "Project Structure" (#-project-structure)
9. "Database Configuration" (#-database-configuration)
10. "Application Routes" (#-application-routes)
11. "Prerequisites" (#-prerequisites)
12. "Installation and Setup" (#-installation-and-setup)
13. "Environment Configuration" (#-environment-configuration)
14. "Running the Application" (#-running-the-application)
15. "Docker Configuration" (#-docker-configuration)
16. "Testing and Verification" (#-testing-and-verification)
17. "Security" (#-security)
18. "Business Workflows" (#-business-workflows)
19. "Challenges and Technical Decisions" (#-challenges-and-technical-decisions)
20. "Future Enhancements" (#-future-enhancements)
21. "Author" (#-author)

---

📖 Project Overview

Sales Savvy is a full-stack e-commerce web application developed to demonstrate the design and implementation of an online shopping platform.

The application provides separate customer and administrator experiences.

Customers can explore products, manage shopping carts, place orders, and complete payments through Razorpay.

Administrators can manage products and users and monitor business performance through reporting dashboards.

The application follows a frontend-backend-database architecture, with Docker-based containerization for application deployment in a local environment.

Project Information

Attribute| Details
Project Name| Sales Savvy E-Commerce
Project Type| Full-Stack Web Application
Domain| E-Commerce
Frontend| React
Backend| Java Spring Boot
Database| MySQL
Payment Gateway| Razorpay
Containerization| Docker
Web Server| Nginx
Backend Port| 9090
Frontend Port| 5175
Database| salessavvyproject

---

🎯 Problem Statement

Traditional shopping systems require customers to visit physical stores or use disconnected digital services to browse products, manage purchases, and track orders.

This project addresses these challenges by providing a centralized online shopping platform.

Proposed Solution

Sales Savvy provides:

- A user-friendly shopping interface.
- Customer registration and authentication.
- Product browsing and category filtering.
- Shopping cart management.
- Online payment integration.
- Order management and order history.
- Administrative product and user management.
- Business performance reporting.

---

✨ Key Features

1. Customer Management

- Customer registration.
- User login and authentication.
- Customer-specific shopping experience.
- Role-based navigation.
- Logout functionality.

2. Product Management

- Product listing.
- Product browsing.
- Category-based filtering.
- Administrative product management.

3. Shopping Cart

- Add products to cart.
- Update cart quantities.
- Remove products from cart.
- View cart details.
- Track cart item count.

4. Order Management

- Order creation.
- Order processing.
- Customer order history.
- Order-related information.

5. Online Payment Integration

- Razorpay payment integration.
- Payment order creation.
- Payment verification.
- Backend payment verification workflow.

6. Admin Dashboard

- Administrative login.
- Product management.
- User management.
- Business reporting.
- Sales performance monitoring.

7. Business Reporting

- Daily sales reports.
- Monthly sales reports.
- Yearly sales reports.
- Overall sales reports.

8. Containerization

- Backend Docker image.
- Frontend Docker image.
- Docker Compose orchestration.
- Nginx reverse proxy.
- Production frontend build using Vite.

---

🧩 Application Modules

Module| Responsibility
Authentication| Registration, login and logout
Customer| Customer-specific application functionality
Product| Product listing and filtering
Shopping Cart| Cart operations and quantity management
Order| Order creation and history
Payment| Razorpay payment processing and verification
Admin| Administrative operations
Reporting| Sales and business reports

---

🖥️ Screenshots

Application screenshots demonstrate the actual user interface and functionality.

Customer Application

Screen| Screenshot
Home Page| "docs/screenshots/home.png"
Registration| "docs/screenshots/register.png"
Customer Dashboard| "docs/screenshots/customer-dashboard.png"
Shopping Cart| "docs/screenshots/cart.png"
Orders| "docs/screenshots/orders.png"

Admin Application

Screen| Screenshot
Admin Login| "docs/screenshots/admin-login.png"
Admin Dashboard| "docs/screenshots/admin-dashboard.png"
Product Management| "docs/screenshots/products.png"
Sales Reports| "docs/screenshots/reports.png"

Add actual screenshots to the corresponding paths before publishing.

---

🛠️ Technology Stack

Frontend

Technology| Purpose
React 19| User interface development
React DOM| Rendering React components
React Router DOM 7| Client-side navigation
JavaScript| Application functionality
HTML5| Application structure
CSS3| Styling and responsive layouts
Vite 8| Development server and production build

Backend

Technology| Purpose
Java 17| Backend programming language
Spring Boot| Backend application framework
Spring Security| Application security
Spring Data JPA| Database persistence
Hibernate| ORM
Maven| Dependency and build management
REST APIs| Frontend-backend communication

Database

Technology| Purpose
MySQL 8| Relational database
JPA/Hibernate| Database interaction
SQL| Database queries and management

Payment Integration

- Razorpay payment gateway.
- Payment order creation.
- Payment verification.

DevOps and Deployment

Technology| Purpose
Docker| Application containerization
Docker Compose| Multi-container orchestration
Nginx| Frontend web server and reverse proxy
Git| Version control
GitHub| Source code management

---

🏗️ System Architecture

Sales Savvy follows a three-layer application architecture.

Architecture Diagram

flowchart TD
    A[Customer / Administrator] --> B[React Frontend]
    B --> C[Nginx Web Server]
    C --> D[Spring Boot Backend]
    D --> E[Spring Security]
    D --> F[Business Logic]
    F --> G[Spring Data JPA]
    G --> H[(MySQL Database)]
    F --> I[Razorpay Payment Gateway]

Architecture Responsibilities

1. Presentation Layer

React handles:

- User interfaces.
- Customer interactions.
- Admin dashboard.
- API communication.
- Client-side navigation.

2. Application Layer

Spring Boot handles:

- REST API requests.
- Authentication and authorization.
- Business logic.
- Product and order operations.
- Payment processing.
- Database communication.

3. Data Layer

MySQL handles:

- Customer information.
- Product information.
- Shopping cart data.
- Order-related records.
- Other application data.

4. Infrastructure Layer

Docker and Nginx handle:

- Application containers.
- Frontend production serving.
- Reverse proxy routing.
- Application startup and orchestration.

---

📂 Project Structure

sales-savvy-ecommerce/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── assets/
│   │   └── ...
│   │
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── package.json
│   ├── package-lock.json
│   └── vite.config.js
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   │
│   ├── Dockerfile
│   └── pom.xml
│
├── docker-compose.yml
├── .env
├── .gitignore
└── README.md

The diagram is a logical overview. Refer to the repository for the exact package and folder names.

---

🗄️ Database Configuration

Database Information

Property| Value
Database Engine| MySQL
Database Version| 8.0
Database Name| salessavvyproject
Host Port| 3307
Container Port| 3306
Hibernate DDL Mode| validate

Database Responsibilities

The database supports the application's core business operations:

- User and role management.
- Product information.
- Shopping cart management.
- Order information.
- Payment-related information.

Database Connection

The backend uses environment-based database configuration.

spring.datasource.url=jdbc:mysql://<DB_HOST>:3306/salessavvyproject
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=validate

The actual database schema is managed separately from the application configuration.

---

🌐 Application Routes

Frontend Routes

Route| Purpose
"/"| Customer home page
"/register"| User registration
"/admin"| Admin login
"/admindashboard"| Admin dashboard
"/customerhome"| Customer home
"/UserCartPage"| Shopping cart
"/orders"| Customer orders

Backend API

The frontend communicates with the Spring Boot backend through HTTP APIs.

Known registration endpoint:

Method| Endpoint| Purpose
POST| "/api/users/register"| User registration

Additional authentication, product, cart, order, payment and reporting endpoints are implemented in the backend. Refer to the actual controller mappings for their complete endpoint list.

---

📋 Prerequisites

Install the following software before running the application:

Software| Required Version
Java JDK| 17
Node.js| 22 or compatible
npm| Compatible with Node.js
MySQL| 8.0
Maven| 3.9 or use project wrapper
Docker Desktop| Installed and running
Git| Latest stable version

---

⚙️ Installation and Setup

Step 1: Clone Repository

git clone <YOUR_GITHUB_REPOSITORY_URL>

cd sales-savvy-ecommerce

Step 2: Configure Database

Create the MySQL database:

CREATE DATABASE salessavvyproject;

Ensure that the MySQL database is accessible and that the backend database user has the necessary permissions.

The application expects the database schema to exist because Hibernate uses "ddl-auto=validate".

Step 3: Configure Environment Variables

Create a root ".env" file using the environment configuration below.

Step 4: Install Frontend Dependencies

cd frontend

npm ci

Step 5: Build Frontend

npm run build

Step 6: Prepare Backend

cd ../backend

mvn clean package -DskipTests

Use the Maven wrapper instead if the repository provides one.

---

🔐 Environment Configuration

Configure the following variables in the root ".env" file.

DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password

RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret

SALESSAVVY_JWT_SECRET=your_secure_jwt_secret

ADMIN_REGISTRATION_KEY=your_admin_registration_key

Important Security Practices

- Never upload the actual ".env" file to GitHub.
- Never expose payment gateway secret keys.
- Use strong JWT secrets.
- Use test credentials when testing payments.
- Keep production credentials separate from development credentials.

---

▶️ Running the Application

Option 1: Run Using Docker

From the project root:

docker compose up -d --build

Access the Application

Component| URL
Frontend| http://localhost:5175
Backend| http://localhost:9090
MySQL| localhost:3307

Option 2: Run Without Docker

Start the backend:

cd backend

mvn spring-boot:run

Start the frontend in another terminal:

cd frontend

npm run dev

The frontend development port is configured as 5174.

Make sure the frontend API configuration and backend CORS settings are appropriate for the selected local ports.

---

🐳 Docker Configuration

The application uses Docker Compose to orchestrate two application services.

Container Architecture

Service| Container| Port Mapping
Backend| sales-savvy-backend| 9090:9090
Frontend| sales-savvy-frontend| 5175:80
MySQL| sales-savvy-mysql| 3307:3306

Database note: MySQL runs in an existing external container and is not managed by the project's Docker Compose file.

Backend Container

- Maven-based build.
- Java 17 runtime.
- Spring Boot application.
- Port 9090.

Frontend Container

- Node.js build environment.
- Vite production build.
- Nginx Alpine runtime.
- Port 80 inside the container.
- Exposed through host port 5175.

Nginx Responsibilities

Nginx provides:

- Static frontend file serving.
- API reverse proxy.
- Backend request forwarding.
- React single-page application fallback.

Useful Docker Commands

Start containers:

docker compose up -d

View running containers:

docker compose ps

View logs:

docker compose logs -f

Stop application containers:

docker compose down

Rebuild application:

docker compose up -d --build

---

🧪 Testing and Verification

The following checks are relevant to validating the application.

Component| Verification
Frontend| Vite production build
Backend| Maven package and startup
Database| MySQL connectivity
Registration| User registration workflow
Authentication| Login workflow
Cart| Cart operations
Payment| Razorpay verification workflow
Docker| Container startup
Nginx| Configuration validation
Integration| Frontend-backend communication

Verified Development Results

- Frontend production build completed successfully.
- Backend Docker image built successfully.
- Frontend Docker image built successfully.
- Docker Compose configuration validated.
- MySQL connectivity checked successfully.
- Nginx configuration checked.
- Frontend and backend container setup established.

These are development verification results, not a claim that every automated test or every production scenario has passed.

---

🛡️ Security

Security-related implementation areas include:

- User authentication.
- Customer and administrator roles.
- Protected application functionality.
- Backend API security.
- Environment-based secrets.
- Payment verification.
- Database credential protection.

The backend is responsible for enforcing sensitive business operations and payment verification.

---

🔄 Business Workflows

Customer Shopping Workflow

flowchart TD
    A[Open Application] --> B[Register / Login]
    B --> C[Browse Products]
    C --> D[Add Products to Cart]
    D --> E[Manage Cart]
    E --> F[Place Order]
    F --> G[Razorpay Payment]
    G --> H[Payment Verification]
    H --> I[Order Information]

Administrator Workflow

flowchart TD
    A[Admin Login] --> B[Admin Dashboard]
    B --> C[Manage Products]
    B --> D[Manage Users]
    B --> E[View Reports]
    E --> F[Daily Reports]
    E --> G[Monthly Reports]
    E --> H[Yearly Reports]
    E --> I[Overall Reports]

---

🧠 Challenges and Technical Decisions

Area| Technical Approach
Frontend-backend integration| React API communication with Spring Boot
Authentication| Backend security and role-based access
Database connectivity| External MySQL container
Payment processing| Razorpay integration and verification
Frontend production serving| Vite production build with Nginx
Containerization| Separate frontend and backend Docker images
API routing| Nginx reverse proxy
Configuration management| Environment variables

Key Engineering Learnings

- Full-stack application development.
- REST API integration.
- Java backend development.
- Relational database management.
- Payment gateway integration.
- Docker image creation.
- Docker Compose orchestration.
- Nginx configuration.
- Application troubleshooting and deployment preparation.

---

🚀 Future Enhancements

Potential improvements:

- Product search and advanced filtering.
- Product reviews and ratings.
- Wishlist functionality.
- Inventory management.
- Email notifications.
- Order tracking.
- Automated CI/CD pipeline.
- Cloud deployment.
- Application monitoring.
- Automated unit and integration test coverage.

---

👨‍💻 Author

Sunil Gabbila

Java Backend Developer | Full-Stack Development Enthusiast

- GitHub: https://github.com/sunil-gabbila
- LinkedIn: [Add LinkedIn Profile]

---

⭐ Support

If you find this project useful, consider giving the repository a star.

Thank you for exploring Sales Savvy E-Commerce Platform!
