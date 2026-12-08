# Blood-Donation-Portal
 Developed a portal to manage, to register and display donor information with age-based eligibility validation(18+).Search functionality to help identify eligible donors and retrieve their details
This is a Node.js + Express + MySQL backend for your Blood Donation Portal project. I’ll explain it API by API in simple viva-friendly language so you can easily answer exam questions.

🔷 1. Basic Setup (Top Part)
✔ Modules
const express = require('express');
const mysql = require("mysql2");
const cors = require("cors");
Express → Backend framework to create APIs
MySQL2 → Connect Node.js with MySQL database
CORS → Allows frontend (HTML/JS) to access backend
✔ App & Middleware
const app = express();
app.use(cors());
app.use(express.json());
express.json() → Converts incoming JSON data into JavaScript object
cors() → Removes cross-origin restrictions
✔ Database Connection
const db = mysql.createConnection({...});
Connects to database:
DB name → blood_portal
user → root
port → 3306
db.connect(...)
Checks if DB is connected or not
SELECT DATABASE() confirms active database
🔷 2. Test API
📌 Route:
GET /
✔ Purpose:
Check if server is running
✔ Response:
Blood Donation Portal Server Running
🔷 3. Register User API
📌 Route:
POST /register
✔ Input:
{
  "name": "Kashvi",
  "email": "abc@gmail.com",
  "password": "123",
  "role": "user",
  "city": "Pune"
}
✔ SQL:
INSERT INTO users (name, email, password, role, city)
VALUES (?, ?, ?, ?, ?)
✔ Purpose:
Registers a new user in users table
✔ Output:
User Registered Successfully
🔷 4. Add Donor API
📌 Route:
POST /add-donor
✔ Input:
{
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "phone": "9876543210",
  "blood_group": "A+",
  "availability": "Yes",
  "city": "Pune"
}
✔ SQL:
INSERT INTO donors (name, email, phone, blood_group, available, city)
VALUES (?, ?, ?, ?, ?, ?)
✔ Purpose:
Adds a donor to donors table
✔ Output:
{ "message": "Donor added successfully" }
🔷 5. Search Donor API
📌 Route:
GET /search-donor?blood_group=A+&city=Pune
✔ SQL:
SELECT * FROM donors
WHERE blood_group = ? AND city = ?
✔ Purpose:
Finds donors based on:
Blood group
City
✔ Special Handling:
if (!result || result.length === 0) {
  return res.json([]);
}
If no donors found → returns empty array ([]) instead of error
✔ Output:
[
  {
    "name": "Rahul",
    "blood_group": "A+",
    "city": "Pune"
  }
]
🔷 6. Request Blood API
📌 Route:
POST /request-blood
✔ Input:
{
  "user_id": 1,
  "blood_group": "B+",
  "city": "Mumbai"
}
✔ SQL:
INSERT INTO requests (user_id, blood_group, city, status)
VALUES (?, ?, ?, 'Pending')
✔ Purpose:
Stores blood request in requests table
Status is set to "Pending"
✔ Output:
{
  "message": "Request submitted successfully",
  "id": 5
}
🔷 7. Donor Alerts API (Notification System)
📌 Route:
GET /donor-alerts
✔ SQL:
SELECT * FROM requests
✔ Purpose:
Shows all blood requests
Used for notifying donors
✔ Output:
[
  {
    "user_id": 1,
    "blood_group": "B+",
    "city": "Mumbai",
    "status": "Pending"
  }
]
🔷 8. Dashboard API
📌 Route:
GET /all-data
✔ SQL:
SELECT u.name, u.email, u.city, d.blood_group, d.available
FROM users u
LEFT JOIN donors d ON u.id = d.user_id
✔ Concept Used:

👉 LEFT JOIN

✔ Purpose:
Combines:
Users table
Donors table
✔ Why LEFT JOIN?
Shows all users, even if they are not donors
✔ Output:
[
  {
    "name": "Kashvi",
    "email": "abc@gmail.com",
    "city": "Pune",
    "blood_group": "A+",
    "available": "Yes"
  }
]
🔷 9. Start Server
app.listen(3000, () => {
  console.log("Server running on port 3000");
});
✔ Purpose:
Runs server on port 3000
