# 📚 CRUD Operations Guide - Local Tourism Guide

## Database Connection Details
- **Host**: localhost
- **Port**: 3306
- **Database**: localtourism
- **User**: root
- **Password**: 12345

---

## 🔧 CRUD Command Reference

### ========================================
### 1. USERS TABLE OPERATIONS
### ========================================

#### CREATE - Add New User
```sql
INSERT INTO users (name, email, password) 
VALUES ('John Doe', 'john@example.com', 'password123');
```

#### READ - Get All Users
```sql
SELECT * FROM users;
SELECT user_id, name, email FROM users;
```

#### READ - Get Specific User by Email
```sql
SELECT * FROM users WHERE email = 'john@example.com';
```

#### READ - Get User by ID
```sql
SELECT * FROM users WHERE user_id = 1;
```

#### UPDATE - Modify User Password
```sql
UPDATE users SET password = 'newpassword456' WHERE user_id = 1;
UPDATE users SET password = 'newpassword456' WHERE email = 'john@example.com';
```

#### UPDATE - Modify User Name
```sql
UPDATE users SET name = 'Jane Doe' WHERE user_id = 1;
```

#### DELETE - Remove User
```sql
DELETE FROM users WHERE user_id = 1;
DELETE FROM users WHERE email = 'john@example.com';
```

---

### ========================================
### 2. PLACES TABLE OPERATIONS
### ========================================

#### CREATE - Add New Place (Tourist Destination)
```sql
INSERT INTO places (name, location, description, category) 
VALUES ('Grand Museum', 'North District', 'World-class museum with art collections', 'Museum');

INSERT INTO places (name, location, description, category) 
VALUES 
('Island Paradise Resort', 'South Beach', 'Tropical resort with white sand beaches', 'Beach'),
('Sky Tower', 'Central Downtown', 'Tall observation tower with city views', 'Landmark');
```

#### READ - Get All Places
```sql
SELECT * FROM places;
```

#### READ - Get All Places with Limited Columns
```sql
SELECT place_id, name, location, category FROM places;
```

#### READ - Get Places by Category
```sql
SELECT * FROM places WHERE category = 'Park';
SELECT * FROM places WHERE category = 'Museum';
SELECT * FROM places WHERE category = 'Beach';
```

#### READ - Get Places by Location
```sql
SELECT * FROM places WHERE location = 'Downtown';
```

#### READ - Search Places by Name
```sql
SELECT * FROM places WHERE name LIKE '%Park%';
SELECT * FROM places WHERE name LIKE '%Museum%';
```

#### READ - Get Specific Place by ID
```sql
SELECT * FROM places WHERE place_id = 1;
```

#### UPDATE - Modify Place Information
```sql
UPDATE places SET name = 'Updated Park Name' WHERE place_id = 1;

UPDATE places SET description = 'Updated description text' WHERE place_id = 1;

UPDATE places SET location = 'New Downtown' WHERE place_id = 1;

UPDATE places SET category = 'Garden' WHERE place_id = 1;

-- Update multiple fields
UPDATE places 
SET name = 'Grand Central Park', description = 'Beautiful park with lake', category = 'Park'
WHERE place_id = 1;
```

#### DELETE - Remove Place
```sql
DELETE FROM places WHERE place_id = 1;
DELETE FROM places WHERE name = 'Central Park';
```

#### READ - Count Total Places
```sql
SELECT COUNT(*) AS total_places FROM places;
```

---

### ========================================
### 3. BOOKINGS TABLE OPERATIONS
### ========================================

#### CREATE - Add New Booking
```sql
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES (1, 1, '2025-12-25', 'CONFIRMED');

-- Multiple bookings
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES 
(1, 2, '2025-12-26', 'CONFIRMED'),
(1, 3, '2025-12-27', 'PENDING'),
(2, 1, '2025-12-24', 'CONFIRMED');
```

#### READ - Get All Bookings
```sql
SELECT * FROM bookings;
```

#### READ - Get Bookings for Specific User
```sql
SELECT * FROM bookings WHERE user_id = 1;
```

#### READ - Get Bookings by Status
```sql
SELECT * FROM bookings WHERE status = 'CONFIRMED';
SELECT * FROM bookings WHERE status = 'PENDING';
SELECT * FROM bookings WHERE status = 'CANCELLED';
```

#### READ - Get Bookings by Date Range
```sql
SELECT * FROM bookings 
WHERE date BETWEEN '2025-12-20' AND '2025-12-31';
```

#### READ - Get Bookings with User and Place Details
```sql
SELECT 
  b.booking_id, 
  u.name AS user_name, 
  p.name AS place_name, 
  b.date, 
  b.status
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id;
```

#### READ - Get Bookings for Specific User with Details
```sql
SELECT 
  b.booking_id, 
  p.name AS place_name, 
  b.date, 
  b.status
FROM bookings b
JOIN places p ON b.place_id = p.place_id
WHERE b.user_id = 1;
```

#### UPDATE - Change Booking Status
```sql
UPDATE bookings SET status = 'CANCELLED' WHERE booking_id = 1;

UPDATE bookings SET status = 'COMPLETED' WHERE booking_id = 1;

-- Update booking date
UPDATE bookings SET date = '2025-12-30' WHERE booking_id = 1;
```

#### DELETE - Cancel Booking
```sql
DELETE FROM bookings WHERE booking_id = 1;
DELETE FROM bookings WHERE user_id = 1 AND place_id = 1;
```

#### READ - Count User Bookings
```sql
SELECT COUNT(*) AS total_bookings FROM bookings WHERE user_id = 1;
```

#### READ - Get Most Booked Places
```sql
SELECT 
  place_id, 
  COUNT(*) AS booking_count 
FROM bookings 
GROUP BY place_id 
ORDER BY booking_count DESC;
```

---

### ========================================
### 4. TRANSPORT_PASS TABLE OPERATIONS
### ========================================

#### CREATE - Add New Transport Pass
```sql
INSERT INTO transport_pass (user_id, type, validity) 
VALUES (1, 'Bus', '2025-12-31');

-- Add different pass types
INSERT INTO transport_pass (user_id, type, validity) 
VALUES 
(1, 'Train', '2025-12-31'),
(2, 'Both', '2026-01-31'),
(1, 'Bus', '2026-06-30');
```

#### READ - Get All Transport Passes
```sql
SELECT * FROM transport_pass;
```

#### READ - Get Passes for Specific User
```sql
SELECT * FROM transport_pass WHERE user_id = 1;
```

#### READ - Get Active Passes (Not Expired)
```sql
SELECT * FROM transport_pass WHERE validity >= CURDATE();
```

#### READ - Get Expired Passes
```sql
SELECT * FROM transport_pass WHERE validity < CURDATE();
```

#### READ - Get Passes by Type
```sql
SELECT * FROM transport_pass WHERE type = 'Bus';
SELECT * FROM transport_pass WHERE type = 'Train';
SELECT * FROM transport_pass WHERE type = 'Both';
```

#### READ - Get Passes with User Details
```sql
SELECT 
  tp.pass_id, 
  u.name AS user_name, 
  tp.type, 
  tp.validity
FROM transport_pass tp
JOIN users u ON tp.user_id = u.user_id;
```

#### READ - Get Active Passes with User Details
```sql
SELECT 
  tp.pass_id, 
  u.name AS user_name, 
  tp.type, 
  tp.validity,
  DATEDIFF(tp.validity, CURDATE()) AS days_remaining
FROM transport_pass tp
JOIN users u ON tp.user_id = u.user_id
WHERE tp.validity >= CURDATE();
```

#### UPDATE - Extend Pass Validity
```sql
UPDATE transport_pass SET validity = '2026-12-31' WHERE pass_id = 1;

-- Update specific user's bus pass
UPDATE transport_pass 
SET validity = '2026-06-30' 
WHERE user_id = 1 AND type = 'Bus';
```

#### UPDATE - Change Pass Type
```sql
UPDATE transport_pass SET type = 'Both' WHERE pass_id = 1;
```

#### DELETE - Remove Transport Pass
```sql
DELETE FROM transport_pass WHERE pass_id = 1;

-- Delete all expired passes
DELETE FROM transport_pass WHERE validity < CURDATE();

-- Delete user's specific pass
DELETE FROM transport_pass WHERE user_id = 1 AND type = 'Bus';
```

#### READ - Count User Passes
```sql
SELECT COUNT(*) AS total_passes FROM transport_pass WHERE user_id = 1;
```

#### READ - Get Pass Statistics
```sql
SELECT 
  type, 
  COUNT(*) AS count 
FROM transport_pass 
GROUP BY type;
```

---

### ========================================
### 5. ADVANCED QUERIES & REPORTING
### ========================================

#### Dashboard Statistics
```sql
-- Total users
SELECT COUNT(*) AS total_users FROM users;

-- Total places
SELECT COUNT(*) AS total_places FROM places;

-- Total bookings
SELECT COUNT(*) AS total_bookings FROM bookings;

-- Total transport passes
SELECT COUNT(*) AS total_passes FROM transport_pass;
```

#### User Activity Report
```sql
SELECT 
  u.user_id,
  u.name,
  u.email,
  COUNT(DISTINCT b.booking_id) AS bookings_count,
  COUNT(DISTINCT tp.pass_id) AS passes_count
FROM users u
LEFT JOIN bookings b ON u.user_id = b.user_id
LEFT JOIN transport_pass tp ON u.user_id = tp.user_id
GROUP BY u.user_id, u.name, u.email;
```

#### Places with Booking Count
```sql
SELECT 
  p.place_id,
  p.name,
  p.category,
  COUNT(b.booking_id) AS booking_count
FROM places p
LEFT JOIN bookings b ON p.place_id = b.place_id
GROUP BY p.place_id, p.name, p.category
ORDER BY booking_count DESC;
```

#### Upcoming Bookings (Next 30 Days)
```sql
SELECT 
  b.booking_id,
  u.name AS user_name,
  p.name AS place_name,
  b.date,
  DATEDIFF(b.date, CURDATE()) AS days_until_visit
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id
WHERE b.date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 30 DAY)
ORDER BY b.date;
```

#### Users with Multiple Bookings
```sql
SELECT 
  u.user_id,
  u.name,
  COUNT(b.booking_id) AS booking_count
FROM users u
JOIN bookings b ON u.user_id = b.user_id
GROUP BY u.user_id, u.name
HAVING COUNT(b.booking_id) > 1
ORDER BY booking_count DESC;
```

#### Bookings by Category
```sql
SELECT 
  p.category,
  COUNT(b.booking_id) AS booking_count
FROM bookings b
JOIN places p ON b.place_id = p.place_id
GROUP BY p.category
ORDER BY booking_count DESC;
```

---

### ========================================
### 6. MAINTENANCE & CLEANUP QUERIES
### ========================================

#### View Table Structures
```sql
DESCRIBE users;
DESCRIBE places;
DESCRIBE bookings;
DESCRIBE transport_pass;
```

#### Check Database Size
```sql
SELECT 
  TABLE_NAME,
  ROUND(((data_length + index_length) / 1024 / 1024), 2) AS size_mb
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'localtourism';
```

#### Backup Data (Export)
```bash
mysqldump -u root -p12345 localtourism > backup_localtourism.sql
```

#### Restore from Backup
```bash
mysql -u root -p12345 localtourism < backup_localtourism.sql
```

#### Clear All Bookings (Careful!)
```sql
DELETE FROM bookings;
```

#### Reset Auto Increment
```sql
ALTER TABLE places AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE bookings AUTO_INCREMENT = 1;
ALTER TABLE transport_pass AUTO_INCREMENT = 1;
```

---

### ========================================
### 7. BULK OPERATIONS
### ========================================

#### Add Multiple Places at Once
```sql
INSERT INTO places (name, location, description, category) VALUES
('Ancient Temple', 'East Valley', 'Historic religious site', 'Historical'),
('Ocean Cliff Trail', 'Coastal Ridge', 'Scenic hiking path', 'Nature'),
('Art Gallery District', 'Downtown Arts', 'Contemporary art exhibition space', 'Museum'),
('Natural Hot Springs', 'Mountain Base', 'Relaxing thermal pools', 'Spa'),
('Safari Park', 'Wildlife Zone', 'Wild animal observation area', 'Zoo');
```

#### Update All Places in a Category
```sql
UPDATE places SET category = 'Heritage Site' WHERE category = 'Historical';
```

#### Delete All Old Bookings (Before Specific Date)
```sql
DELETE FROM bookings WHERE date < '2025-01-01';
```

#### Add Test Users
```sql
INSERT INTO users (name, email, password) VALUES
('Alice Johnson', 'alice@example.com', 'pass123'),
('Bob Smith', 'bob@example.com', 'pass456'),
('Carol Davis', 'carol@example.com', 'pass789');
```

---

## 📝 Usage Tips

1. **Always make backups** before running DELETE queries
2. **Use WHERE clauses carefully** to avoid deleting unintended data
3. **Check row counts** before and after operations: `SELECT COUNT(*) FROM table_name;`
4. **Test queries first** on a development database
5. **Use transactions** for complex multi-table operations:
   ```sql
   START TRANSACTION;
   -- Your SQL statements here
   COMMIT;  -- or ROLLBACK to undo
   ```

6. **Set SAFE_UPDATES** to prevent accidental deletions:
   ```sql
   SET SQL_SAFE_UPDATES = 1;  -- Enable
   SET SQL_SAFE_UPDATES = 0;  -- Disable (use carefully)
   ```

---

## 🔒 Security Notes

- Never use plaintext passwords in production
- Always use parameterized queries in application code
- Validate and sanitize all user inputs
- Use encryption for sensitive data
- Regular security audits and backups are recommended
