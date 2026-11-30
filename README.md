# 🛒 Sales Savvy – E-Commerce Platform

A full-stack e-commerce application built with **Java, Spring Boot, React, and MySQL**, featuring secure authentication, product management, shopping cart, order processing, Razorpay payment integration, and an admin dashboard.

## 🚀 Tech Stack

##   Java
##   Springboot
##   React.js
##   MySql
##   Docker
##   Postman

## ✨ Key Features

- **Authentication:** User registration, login, and role-based access.
- **Product Management:** Browse, list, and manage products.
- **Shopping Cart:** Add, update, and remove cart items.
- **Order Management:** Place orders and view order history.
- **Payment Integration:** Razorpay payment creation and verification.
- **Admin Dashboard:** Manage products, users, and business activities.
- **Sales Reports:** Daily, monthly, and yearly sales reports.
- **Docker Deployment:** Containerized frontend and backend with Nginx.

# 🖥️ Application Screenshots

## 👤 Customer Application

Explore the customer-facing interface of Sales Savvy.

<table>
  <tr>
    <td align="center"><strong>🏠 Home Page</strong></td>
    <td align="center"><strong>📝 User Registration</strong></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/5e6cb50e-69f4-48fe-aa9d-bcbe8e028490" width="100%" alt="Customer Home Page"/></td>
    <td><img src="https://github.com/user-attachments/assets/00092f62-1bd2-4940-b962-7b5a99bd599b" width="100%" alt="User Registration"/></td>
  </tr>
  <tr>
    <td align="center"><strong>📊 Customer Dashboard</strong></td>
    <td align="center"><strong>🛒 Shopping Cart</strong></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/42efefb2-f138-42b3-9282-761f351fcc1c" width="100%" alt="Customer Dashboard"/></td>
    <td><img src="https://github.com/user-attachments/assets/49125c4c-23b1-4a88-a069-8f0beda1de92" width="100%" alt="Shopping Cart"/></td>
  </tr>
</table>

---

## 🛠️ Admin Application

Manage products and monitor application activities through the admin interface.

<table>
  <tr>
    <td align="center"><strong>📈 Admin Dashboard</strong></td>
    <td align="center"><strong>📦 Product Management</strong></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/44a82437-59f4-43f3-b592-12b30547b358" width="100%" alt="Admin Dashboard"/></td>
    <td><img src="https://github.com/user-attachments/assets/4512515a-a661-4f50-9b9b-2e921d7f30af" width="100%" alt="Product Management"/></td>
  </tr>
</table>

---

## 🐳 Docker Deployment

Docker images and container configuration used for application deployment.

<p align="center">
  <strong>Docker Images & Containers</strong><br/>
  <img src="https://github.com/user-attachments/assets/3630f174-2730-42b3-876e-31606bd66628" width="85%" alt="Docker Images and Containers"/>
</p>


## 🏗️ System Architecture

```text
           Customer / Admin
                  |
                  v
             React Frontend
                  |
                  v
              Nginx Server
                  |
                  v
          Spring Boot Backend
                  |
          +-------+--------+
          |       |        |
          v       v        v
       MySQL   Spring    Razorpay
               Security  Gateway
```

## 🛠️ Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React 19, JavaScript, HTML, CSS, Vite |
| Backend | Java 17, Spring Boot, Spring Security |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Payment | Razorpay |
| Build Tool | Maven, npm |
| Deployment | Docker, Docker Compose, Nginx |
| Version Control | Git, GitHub |

## 📂 Project Structure

```text
sales-savvy-ecommerce/
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── Dockerfile
│   └── package.json
│
├── backend/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── docs/
│   └── screenshots/
│
├── docker-compose.yml
├── .env
└── README.md
```

## ⚙️ Prerequisites

- Java JDK 17
- Node.js 22+
- MySQL 8.0
- Maven 3.9+
- Docker Desktop
- Git

## 📥 Installation & Setup

**1. Clone the Repository**

```bash
git clone https://github.com/sunil-gabbila/sales-savvy-ecommerce.git

cd sales-savvy-ecommerce
```

**2. Configure MySQL**

Create the database:

```sql
CREATE DATABASE salessavvyproject;
```

**3. Configure Environment Variables**

Create a `.env` file in the project root:

```env
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password

RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret

SALESSAVVY_JWT_SECRET=your_jwt_secret
ADMIN_REGISTRATION_KEY=your_admin_key
```

**4. Install Frontend Dependencies**

```bash
cd frontend
npm ci
```

**5. Build Backend**

```bash
cd ../backend
mvn clean package -DskipTests
```

## ▶️ Run the Application

### Option 1: Docker (Recommended)

From the project root:

```bash
docker compose up -d --build
```

### Option 2: Run Locally

Start the backend:

```bash
cd backend
mvn spring-boot:run
```

Start the frontend in another terminal:

```bash
cd frontend
npm run dev
```

## 🌐 Application URLs

| Component | URL |
|---|---|
| Frontend (Docker) | http://localhost:5175 |
| Frontend (Local) | http://localhost:5174 |
| Backend | http://localhost:9090 |
| MySQL | localhost:3307 |

## 🐳 Docker Commands

```bash
# Start containers
docker compose up -d

# View running containers
docker compose ps

# View application logs
docker compose logs -f

# Stop containers
docker compose down

# Rebuild containers
docker compose up -d --build
```

**Note:** MySQL runs in an existing external Docker container and is not managed by the project's Docker Compose configuration.

## 🔐 Security

- Role-based access for customers and administrators.
- Backend authentication and authorization.
- Environment-based credential management.
- Razorpay payment verification.
- Sensitive configuration excluded from version control.

**Important:** Never commit your `.env` file or expose API secret keys.

## 🧪 Development Verification

- Frontend production build completed successfully.
- Backend and frontend Docker images built successfully.
- Docker Compose configuration validated.
- MySQL connectivity verified.
- Nginx configuration checked.

## 🚀 Future Enhancements

- Product search and advanced filtering.
- Wishlist and product reviews.
- Inventory management.
- Email notifications.
- Automated testing and CI/CD.
- Cloud deployment.

## 👨‍💻 Author

**Sunil Gabbila**

Java Backend Developer | Full-Stack Developer

- GitHub: https://github.com/sunil-gabbila
- LinkedIn: https://www.linkedin.com/in/sunil-gabbila2003

---

⭐ If you find this project useful, consider giving the repository a star!
