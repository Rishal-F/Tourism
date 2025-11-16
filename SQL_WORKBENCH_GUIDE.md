# SQL Workbench Setup & Guide

## ✅ YES! You Will See Your Tables

When you open **MySQL Workbench**, you'll see all your tables and data!

---

## 🔍 What You'll See in Workbench

### Database Structure:
```
localtourism (Database)
├── bookings (Table)
├── places (Table)
├── transport_pass (Table)
└── users (Table)
```

### Current Data Summary:

#### 📍 Places Table (12 rows)
| ID | Name | Location | Category |
|----|------|----------|----------|
| 1 | Central Park | Downtown | Park |
| 2 | City Museum | Old Town | Museum |
| 3 | Eiffel Tower Replica | North District | Landmark |
| 4 | Sandy Beach Resort | Coastal Area | Beach |
| 5 | Mountain Peak Trail | Mountain Range | Nature |
| 6 | Historic Cathedral | Old Town | Religious |
| 7 | Botanical Gardens | West Side | Garden |
| 8 | Adventure Zoo | Outskirts | Zoo |
| 9 | Sunset Viewpoint | Hills | Scenic View |
| 10 | Local Night Market | Downtown | Market |
| 11 | Ancient Ruins | Eastern Valley | Historical |
| 12 | Waterfall Cave | Forest Area | Nature |

#### 👤 Users Table (1 row)
| user_id | name | email | password |
|---------|------|-------|----------|
| 1 | Maria | maria@gmail.com | 123 |

#### 📅 Bookings Table (empty - added when users book)
| booking_id | user_id | place_id | date | status |

#### 🎫 Transport Pass Table (empty - added when users apply passes)
| pass_id | user_id | type | validity |

---

## 🚀 How to Connect in SQL Workbench

### Step 1: Open MySQL Workbench
- Launch **MySQL Workbench** from your applications

### Step 2: Create a New Connection (if needed)
Click **"MySQL Connections"** → **"+"**

**Fill in these details:**
| Field | Value |
|-------|-------|
| **Connection Name** | LocalTourismGuide (or any name) |
| **Hostname** | localhost |
| **Port** | 3306 |
| **Username** | root |
| **Password** | 12345 |

### Step 3: Click "Test Connection"
Should show: ✅ "Successfully made the MySQL connection"

### Step 4: Click "OK"

---

## 📊 Browse Your Data in Workbench

### 1. **Connect to the Server**
   - Double-click your connection
   - Enter password: `12345`

### 2. **Open the Database**
   - In left sidebar, expand **"SCHEMAS"**
   - Look for **"localtourism"** (highlighted)

### 3. **View Tables**
   - Expand `localtourism`
   - You'll see 4 tables:
     - ✅ `bookings`
     - ✅ `places`
     - ✅ `transport_pass`
     - ✅ `users`

### 4. **View Table Data**
   - Right-click any table
   - Select **"Select Rows - Limit 1000"**
   - Or double-click the table name
   - See all data in the results tab

### 5. **View Table Structure**
   - Right-click table → **"Alter Table"**
   - Or right-click → **"Copy CREATE Statement"**
   - See all columns, data types, constraints

---

## 🔧 Common Tasks in Workbench

### View All Places:
```sql
SELECT * FROM localtourism.places;
```
Then click ⚡ (Execute) button or press `Ctrl+Enter`

### View All Users:
```sql
SELECT * FROM localtourism.users;
```

### View Bookings:
```sql
SELECT * FROM localtourism.bookings;
```
(Will be empty until you make bookings in the app)

### Count Records:
```sql
SELECT COUNT(*) FROM localtourism.places;  -- Should show: 12
SELECT COUNT(*) FROM localtourism.users;   -- Should show: 1
```

### Add a New User (Test):
```sql
INSERT INTO localtourism.users (name, email, password) 
VALUES ('John Doe', 'john@example.com', 'password123');
```

### Update a Record:
```sql
UPDATE localtourism.users 
SET password = 'newpass' 
WHERE user_id = 1;
```

### Delete a Record:
```sql
DELETE FROM localtourism.bookings 
WHERE booking_id = 1;
```

---

## 📋 Table Schemas

### Users Table:
```sql
CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  email VARCHAR(50) UNIQUE,
  password VARCHAR(100)
);
```

### Places Table:
```sql
CREATE TABLE places (
  place_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  location VARCHAR(50),
  description TEXT,
  category VARCHAR(30)
);
```

### Bookings Table:
```sql
CREATE TABLE bookings (
  booking_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  place_id INT,
  date DATE,
  status VARCHAR(20),
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (place_id) REFERENCES places(place_id)
);
```

### Transport Pass Table:
```sql
CREATE TABLE transport_pass (
  pass_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  type VARCHAR(30),
  validity DATE,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

---

## 💡 Tips & Tricks

### 🔍 Search Tables:
- Use the **"Search"** panel on the left
- Type table name → finds it instantly

### 📈 Export Data:
- Right-click table → **"Export Table Data as SQL"**
- Or export to CSV/Excel

### 🔐 View Foreign Keys:
- Click table → **"Foreign Keys"** tab
- See relationships between tables

### 🔄 Refresh Data:
- Press `F5` to refresh current query results

### 💾 Auto-Save Queries:
- All queries in Workbench are saved automatically

### 🎨 Theme:
- Edit → **Preferences** → **Appearance**
- Choose Dark Mode, Light Mode, or High Contrast

---

## ✨ Your Connection Info Summary

```
Hostname: localhost
Port: 3306
Database: localtourism
Username: root
Password: 12345
```

**All tables are already created and ready to use!**

---

## 🆘 Troubleshooting

### "Cannot connect to database"
- ✅ Make sure MySQL Server is running
  - Check Windows Services (search "services")
  - Find "MySQL80" or "MySQL Server" → should be "Running"

### "Access denied for user 'root'@'localhost'"
- ✅ Password is incorrect
- ✅ Check: `password = 12345`

### "Unknown database 'localtourism'"
- ✅ Database wasn't created yet
- ✅ Run: `CREATE DATABASE localtourism;`

### "Table 'localtourism.places' doesn't exist"
- ✅ Run the `create_tables.sql` script
- ✅ File location: `sql/create_tables.sql` in project

---

## 🎯 Next Steps

1. ✅ Open MySQL Workbench
2. ✅ Connect using credentials above
3. ✅ Expand `localtourism` in Schemas
4. ✅ Click tables to view data
5. ✅ Run SQL queries
6. ✅ Monitor data as you use the JavaFX application

**When you register/book/apply transport in the app → the data appears here!**

---

**Last Updated:** November 14, 2025  
**Application:** Local Tourism Guide v1.0
