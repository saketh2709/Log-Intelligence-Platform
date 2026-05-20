# 🚀 Log Intelligence Platform

An enterprise-grade AI-powered Log Intelligence and Monitoring Platform built using:

- Spring Boot
- React + Vite
- PostgreSQL
- JWT Authentication
- Tailwind CSS
- Recharts

---

# 📌 Introduction

Modern distributed systems generate massive amounts of logs every second.

This platform helps organizations:

- Monitor logs in real-time
- Detect failures instantly
- Analyze operational health
- Detect unstable services
- Predict system anomalies
- Visualize log analytics

---

# 🧠 Core Features

## ✅ Authentication

- User Registration
- JWT Login
- Persistent User Sessions
- Secure APIs

---

## ✅ Real-Time Dashboard

- Total Logs
- Errors
- Warnings
- Info Logs
- Auto Refresh

---

## ✅ AI Insights

The system intelligently detects:

- Repeated failures
- Service instability
- Latency spikes
- Error bursts
- Operational anomalies

---

## ✅ Service Monitoring

### Healthy Services
Detects stable services.

### Unstable Services
Detects services producing excessive failures.

### Slow Services
Detects latency-related warning patterns.

---

## ✅ Analytics

- Bar Charts
- Log Distribution
- Error Analytics
- Operational Monitoring

---

## ✅ Live Logs

View logs in real-time with:

- Severity colors
- Service names
- Timestamps

---

## ✅ Search & Filtering

- Search logs by keyword
- Filter by:
  - ERROR
  - WARN
  - INFO

---

## ✅ Export Logs

Export logs as:

- CSV
- JSON

---

# 🏗️ System Architecture

```txt
Frontend (React)
        ↓
REST APIs
        ↓
Backend (Spring Boot)
        ↓
PostgreSQL Database
```

---

# 🔄 Application Flowchart

```txt
User
 ↓
Landing Page
 ↓
Register/Login
 ↓
JWT Authentication
 ↓
Dashboard Access
 ↓
Live Log Monitoring
 ↓
AI Insight Generation
 ↓
Analytics & Visualization
```

---

# 🧰 Tech Stack

## Frontend

- React
- Vite
- Tailwind CSS
- Axios
- React Router
- Recharts

## Backend

- Spring Boot
- Spring Security
- JWT
- JPA/Hibernate

## Database

- PostgreSQL

---

# 🔐 Security Features

- JWT Token Authentication
- Password Encryption
- Protected APIs
- Role-based Architecture Ready

---

# ⚡ Future Enhancements

## 🔥 Kafka Streaming

Real-time distributed log ingestion.

---

## 🔥 WebSockets

Instant dashboard updates without polling.

---

## 🔥 Machine Learning Predictions

Predict:

- service failures
- outage risks
- anomaly spikes

---

## 🔥 Docker Deployment

Containerized architecture for production deployment.

---

## 🔥 Cloud Deployment

Deploy to:

- AWS
- Railway
- Render
- Vercel

---

# 🧪 Testing

## Backend Testing

Use Postman:

### Register

```http
POST /auth/register
```

### Login

```http
POST /auth/login
```

### Dashboard Stats

```http
GET /api/dashboard/stats
```

---

## Frontend Testing

```bash
npm run dev
```

---

# ⚙️ Backend Setup

## Step 1

```bash
cd backend
```

## Step 2

Configure:

```properties
application.properties
```

## Step 3

Run:

```bash
mvn spring-boot:run
```

---

# ⚙️ Frontend Setup

## Step 1

```bash
cd frontend
```

## Step 2

Install dependencies:

```bash
npm install
```

## Step 3

Run:

```bash
npm run dev
```

---

# 🗄️ Database Setup

Create PostgreSQL database:

```sql
CREATE DATABASE loginIntelligence;
```

Update:

```properties
spring.datasource.url
spring.datasource.username
spring.datasource.password
```

---

# 📊 Example Insights

- PaymentService experiencing high error rate
- AuthService latency increasing
- Repeated timeout pattern detected
- InventoryService operating normally

---

# 📁 Project Domains Covered

- AI Log Analytics
- Monitoring Systems
- Distributed Systems
- DevOps
- Backend Engineering
- Full Stack Development
- Cyber Monitoring
- Operational Intelligence
- Data Visualization

---

# 👨‍💻 Author

## Saketh Kanneluru

Computer Science Engineer  
AI + Backend + Cloud Enthusiast

---

# 📜 License

This project is licensed under the MIT License.

---

# ⭐ Conclusion

The Log Intelligence Platform provides a scalable enterprise foundation for:

- monitoring distributed systems
- detecting operational anomalies
- visualizing infrastructure health
- generating AI-powered insights

This project demonstrates full-stack engineering, backend architecture, authentication, analytics, monitoring systems, and real-time operational intelligence.