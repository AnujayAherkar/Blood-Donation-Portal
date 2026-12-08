# Blood-Donation-Portal
 Developed a portal to manage, to register and display donor information with age-based eligibility validation(18+).Search functionality to help identify eligible donors and retrieve their details
This is a Node.js + Express + MySQL backend for your Blood Donation Portal project. I’ll explain it API by API in simple viva-friendly language so you can easily answer exam questions.

# 🩸 Blood Donation Portal – Backend API Documentation

## 1. Project Overview

The Blood Donation Portal is a backend application developed using **Node.js, Express.js, and MySQL**. It provides REST APIs for user registration, donor management, blood requests, donor search, and dashboard information.

## 2. Technologies Used

- **Node.js** – Backend runtime environment
- **Express.js** – Web application framework
- **MySQL** – Relational database
- **CORS** – Cross-Origin Resource Sharing
- **MySQL2** – Database connectivity

## 3. Basic Setup

### Import Required Modules

```javascript
const express = require('express');
const mysql = require('mysql2');
const cors = require('cors');

const app = express();

app.use(cors());
app.use(express.json());
```

### Database Connection

```javascript
const db = mysql.createConnection({
    host: 'localhost',
    user: 'root',
    password: '',
    database: 'blood_portal'
});

db.connect((err) => {
    if (err) {
        console.log('Database connection failed');
        return;
    }
    console.log('Database Connected Successfully');
});
```

### Check Database Connection

```sql
SELECT DATABASE();
```

This confirms the currently active database.

---

## 4. API Endpoints

### 4.1 Test API

**Route:** `GET /`

**Purpose:** Checks whether the server is running.

**Response:**

```json
{
  "message": "Blood Donation Portal Server Running"
}
```

### 4.2 Register User API

**Route:** `POST /register`

**Input:**

```json
{
  "name": "Kashvi",
  "email": "abc@gmail.com",
  "password": "1234",
  "role": "user",
  "city": "Pune"
}
```

**SQL Query:**

```sql
INSERT INTO users (name, email, password, role, city)
VALUES (?, ?, ?, ?, ?);
```

**Purpose:** Registers a new user in the users table.

**Output:**

```json
{
  "message": "User Registered Successfully"
}
```

### 4.3 Add Donor API

**Route:** `POST /add-donor`

**Input:**

```json
{
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "phone": "9876543210",
  "blood_group": "A+",
  "available": "Yes",
  "city": "Pune"
}
```

**SQL Query:**

```sql
INSERT INTO donors
(name, email, phone, blood_group, available, city)
VALUES (?, ?, ?, ?, ?, ?);
```

**Purpose:** Adds a new donor to the donors table.

**Output:**

```json
{
  "message": "Donor added successfully"
}
```

### 4.4 Search Donor API

**Route:** `GET /search-donor?blood_group=A+&city=Pune`

**SQL Query:**

```sql
SELECT *
FROM donors
WHERE blood_group = ? AND city = ?;
```

**Purpose:** Finds donors based on blood group and city.

**Special Handling:**

- If donors are found, return the donor records.
- If no donors are found, return an empty array.

**Output:**

```json
[
  {
    "name": "Rahul",
    "blood_group": "A+",
    "city": "Pune"
  }
]
```

### 4.5 Request Blood API

**Route:** `POST /request-blood`

**Input:**

```json
{
  "user_id": 1,
  "blood_group": "B+",
  "city": "Mumbai"
}
```

**SQL Query:**

```sql
INSERT INTO requests
(user_id, blood_group, city, status)
VALUES (?, ?, ?, 'Pending');
```

**Purpose:** Stores a blood request in the requests table.

**Output:**

```json
{
  "message": "Request submitted successfully",
  "id": 5
}
```

### 4.6 Donor Alerts API (Notification System)

**Route:** `GET /donor-alerts`

**SQL Query:**

```sql
SELECT *
FROM requests;
```

**Purpose:** Displays all blood requests received by the system.

**Output:**

```json
[
  {
    "user_id": 1,
    "blood_group": "B+",
    "city": "Mumbai",
    "status": "Pending"
  }
]
```

### 4.7 Dashboard API

**Route:** `GET /all-data`

**SQL Query:**

```sql
SELECT
    u.name,
    u.email,
    u.city,
    d.blood_group,
    d.available
FROM users u
LEFT JOIN donors d ON u.id = d.user_id;
```

**Concept Used: LEFT JOIN**

**Purpose:**

- Combines the Users table and Donors table.
- Displays all users, even if they are not donors.
- Retrieves matching donor information when available.

**Output:**

```json
[
  {
    "name": "Kashvi",
    "email": "abc@gmail.com",
    "city": "Pune",
    "blood_group": "A+",
    "available": "Yes"
  }
]
```

---

## 5. Server Configuration

### Start the Server

```javascript
app.listen(3000, () => {
    console.log("Server running on port 3000");
});
```

**Purpose:** Starts the backend server on port 3000.

**Local Server URL:**

```text
http://localhost:3000
```

---

## 6. Important SQL Concept – LEFT JOIN

LEFT JOIN combines records from two tables based on a matching column.

**Syntax:**

```sql
SELECT columns
FROM table1
LEFT JOIN table2
ON table1.id = table2.id;
```

**Advantages:**

1. Displays all records from the left table.
2. Retrieves matching records from the right table.
3. Returns NULL when no matching record exists.

---

## 7. Project Features

- User Registration
- Donor Registration
- Search Donors by Blood Group and City
- Blood Request Submission
- Donor Alerts
- Dashboard Data Retrieval
- MySQL Database Integration
- REST API Development

## 8. Conclusion

The Blood Donation Portal backend provides REST APIs for managing users, donors, and blood requests. Node.js and Express.js handle backend operations, while MySQL stores and manages application data.
