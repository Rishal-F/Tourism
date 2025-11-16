# Booking Management - CRUD Operations Guide

## 📋 Overview

This guide covers complete CRUD operations for the **bookings** table in the Local Tourism Guide application.

**Table Location:** `localtourism.bookings`

---

## 🗄️ Bookings Table Structure

```sql
CREATE TABLE bookings (
  booking_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  place_id INT NOT NULL,
  date DATE NOT NULL,
  status VARCHAR(20) DEFAULT 'CONFIRMED',
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (place_id) REFERENCES places(place_id)
);
```

### Column Details:
| Column | Type | Description |
|--------|------|-------------|
| `booking_id` | INT (PK, Auto-increment) | Unique booking identifier |
| `user_id` | INT (FK) | Reference to user making booking |
| `place_id` | INT (FK) | Reference to place being booked |
| `date` | DATE | Visit date for the booking |
| `status` | VARCHAR(20) | Status: CONFIRMED, CANCELLED, PENDING |

---

## ✅ CREATE (INSERT) - Add New Booking

### From JavaFX Application:
1. Log in to the application
2. Click **"Book Selected"** or go to Booking screen
3. Enter **Place ID** and **Visit Date** (YYYY-MM-DD)
4. Click **"✓ CREATE BOOKING"** button
5. Message: "✓ Booking confirmed!"

### SQL Command - CREATE:
```sql
-- Insert a new booking
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES (1, 3, '2025-12-25', 'CONFIRMED');
```

### Insert Multiple Bookings:
```sql
INSERT INTO bookings (user_id, place_id, date, status) VALUES
(1, 1, '2025-12-20', 'CONFIRMED'),
(1, 4, '2025-12-22', 'CONFIRMED'),
(1, 7, '2025-12-27', 'CONFIRMED');
```

### Required Fields:
- `user_id` - Must exist in users table
- `place_id` - Must exist in places table (1-12)
- `date` - Format: YYYY-MM-DD
- `status` - Optional (defaults to 'CONFIRMED')

### Validation Rules:
✅ user_id must exist in users table  
✅ place_id must exist in places table  
✅ date must be valid date format  
✅ status should be: CONFIRMED, CANCELLED, PENDING

---

## 🔍 READ (SELECT) - Retrieve Booking Data

### From JavaFX Application:
1. Go to Booking Management screen
2. Expand **"🔍 SEARCH BOOKING"** section
3. Enter **Booking ID**
4. Click **"🔎 GET BOOKING DETAILS"** button
5. All booking details auto-populate above

### SQL Commands - READ:

#### Get All Bookings:
```sql
SELECT * FROM bookings;
```

#### Get User's Bookings:
```sql
-- Maria's bookings (user_id = 1)
SELECT * FROM bookings WHERE user_id = 1;
```

#### Get Booking by ID:
```sql
SELECT * FROM bookings WHERE booking_id = 1;
```

#### Get Bookings for a Specific Place:
```sql
-- All bookings for Central Park (place_id = 1)
SELECT * FROM bookings WHERE place_id = 1;
```

#### Get Bookings by Date:
```sql
-- Bookings on Christmas 2025
SELECT * FROM bookings WHERE date = '2025-12-25';
```

#### Get Bookings by Status:
```sql
-- All confirmed bookings
SELECT * FROM bookings WHERE status = 'CONFIRMED';

-- All cancelled bookings
SELECT * FROM bookings WHERE status = 'CANCELLED';
```

#### Complex Query - User's Bookings with Place Details:
```sql
SELECT 
  b.booking_id,
  b.date,
  b.status,
  p.name AS place_name,
  p.location,
  p.category,
  u.name AS user_name
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id
WHERE b.user_id = 1
ORDER BY b.date DESC;
```

#### Count Bookings:
```sql
-- Total bookings
SELECT COUNT(*) as total_bookings FROM bookings;

-- Bookings per user
SELECT user_id, COUNT(*) as booking_count 
FROM bookings 
GROUP BY user_id;

-- Bookings per place
SELECT place_id, COUNT(*) as booking_count 
FROM bookings 
GROUP BY place_id;
```

### Output Examples:
```
booking_id | user_id | place_id | date       | status
-----------|---------|----------|------------|--------
1          | 1       | 3        | 2025-12-25 | CONFIRMED
2          | 1       | 4        | 2025-12-22 | CONFIRMED
3          | 1       | 7        | 2025-12-27 | CONFIRMED
```

---

## ✏️ UPDATE - Modify Existing Booking

### From JavaFX Application:
1. Go to Booking Management screen
2. Expand **"🔍 SEARCH BOOKING"** section
3. Enter **Booking ID** to load details
4. Expand **"✏️ UPDATE BOOKING"** section
5. Modify **Place ID** and/or **Date**
6. Click **"📝 UPDATE BOOKING"** button
7. Message: "✓ Booking updated successfully!"

### SQL Commands - UPDATE:

#### Change Booking Date:
```sql
UPDATE bookings 
SET date = '2025-12-26' 
WHERE booking_id = 1;
```

#### Change Place:
```sql
UPDATE bookings 
SET place_id = 5 
WHERE booking_id = 1;
```

#### Change Status to Cancelled:
```sql
UPDATE bookings 
SET status = 'CANCELLED' 
WHERE booking_id = 1;
```

#### Update Multiple Fields:
```sql
UPDATE bookings 
SET 
  place_id = 6,
  date = '2025-12-28',
  status = 'CONFIRMED'
WHERE booking_id = 1 AND user_id = 1;
```

#### Update All User's Bookings:
```sql
UPDATE bookings 
SET status = 'CANCELLED' 
WHERE user_id = 1;
```

#### Update All Bookings for a Place:
```sql
UPDATE bookings 
SET status = 'PENDING' 
WHERE place_id = 1;
```

### Validation Before Update:
```sql
-- Check if booking exists
SELECT * FROM bookings WHERE booking_id = 1;

-- Verify user owns this booking
SELECT * FROM bookings WHERE booking_id = 1 AND user_id = 1;

-- Verify place exists
SELECT * FROM places WHERE place_id = 6;
```

---

## 🗑️ DELETE - Remove Booking

### From JavaFX Application:
1. Go to Booking Management screen
2. Expand **"🗑️ DELETE BOOKING"** section
3. Enter **Booking ID** to delete
4. ⚠️ Review warning: "This action cannot be undone!"
5. Click **"🗑️ DELETE BOOKING"** button
6. Message: "✓ Booking deleted successfully!"

### SQL Commands - DELETE:

#### Delete Single Booking:
```sql
DELETE FROM bookings WHERE booking_id = 1;
```

#### Delete User's Booking:
```sql
-- Only delete if it belongs to user
DELETE FROM bookings 
WHERE booking_id = 1 AND user_id = 1;
```

#### Delete All User's Bookings:
```sql
DELETE FROM bookings WHERE user_id = 1;
```

#### Delete Bookings for Specific Place:
```sql
DELETE FROM bookings WHERE place_id = 3;
```

#### Delete Past Bookings:
```sql
DELETE FROM bookings WHERE date < CURDATE();
```

#### Delete Cancelled Bookings:
```sql
DELETE FROM bookings WHERE status = 'CANCELLED';
```

#### Soft Delete (Recommended):
Instead of physically deleting, mark as cancelled:
```sql
UPDATE bookings 
SET status = 'CANCELLED' 
WHERE booking_id = 1;
```

### Safety Check Before Delete:
```sql
-- Always verify before deleting
SELECT * FROM bookings WHERE booking_id = 1;

-- Then delete
DELETE FROM bookings WHERE booking_id = 1;
```

---

## 📊 Complete Workflow Examples

### Example 1: User Books a Place
```sql
-- Step 1: Create booking
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES (1, 3, '2025-12-25', 'CONFIRMED');

-- Step 2: Verify creation
SELECT * FROM bookings WHERE booking_id = LAST_INSERT_ID();

-- Expected result: Booking created with ID (auto-incremented)
```

### Example 2: User Changes Visit Date
```sql
-- Step 1: Find booking
SELECT * FROM bookings WHERE booking_id = 1 AND user_id = 1;

-- Step 2: Update date
UPDATE bookings 
SET date = '2026-01-15' 
WHERE booking_id = 1 AND user_id = 1;

-- Step 3: Verify update
SELECT * FROM bookings WHERE booking_id = 1;
```

### Example 3: User Cancels Booking
```sql
-- Step 1: Verify booking exists
SELECT * FROM bookings WHERE booking_id = 1;

-- Step 2: Cancel (soft delete)
UPDATE bookings 
SET status = 'CANCELLED' 
WHERE booking_id = 1;

-- Or delete permanently
DELETE FROM bookings WHERE booking_id = 1;

-- Step 3: Verify cancellation
SELECT COUNT(*) FROM bookings WHERE booking_id = 1;
```

### Example 4: View All Bookings with Details
```sql
SELECT 
  b.booking_id,
  u.name AS user,
  p.name AS place,
  b.date,
  b.status,
  p.location,
  p.category
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id
ORDER BY b.date DESC;
```

---

## 🔐 Security Best Practices

### In Application Code:
✅ Use **PreparedStatement** to prevent SQL injection  
✅ Verify **user_id** ownership before operations  
✅ Validate **place_id** exists before inserting  
✅ Validate **date** format before processing

### In Database:
✅ Use **Foreign Key Constraints** (already set up)  
✅ Set **NOT NULL** constraints on important columns  
✅ Use **DEFAULT** values for status  
✅ Create **INDEXES** on frequently queried columns

### Recommended Indexes:
```sql
CREATE INDEX idx_user_id ON bookings(user_id);
CREATE INDEX idx_place_id ON bookings(place_id);
CREATE INDEX idx_date ON bookings(date);
CREATE INDEX idx_status ON bookings(status);
```

---

## 🆘 Troubleshooting

### Error: "Foreign Key Constraint Failed"
**Cause:** user_id or place_id doesn't exist  
**Solution:** 
```sql
-- Verify user exists
SELECT * FROM users WHERE user_id = 1;
-- Verify place exists
SELECT * FROM places WHERE place_id = 3;
```

### Error: "Invalid Date Format"
**Cause:** Date not in YYYY-MM-DD format  
**Solution:** Use correct format:
```sql
-- Correct
INSERT INTO bookings VALUES (..., '2025-12-25', ...);
-- Incorrect
INSERT INTO bookings VALUES (..., '25-12-2025', ...);
```

### Error: "Booking Not Found"
**Cause:** booking_id doesn't exist or belongs to different user  
**Solution:**
```sql
-- Check all your bookings
SELECT * FROM bookings WHERE user_id = 1;
```

### Restore Accidentally Deleted Booking
**Note:** Once deleted, cannot be recovered. Use soft deletes instead:
```sql
-- Update status instead of deleting
UPDATE bookings SET status = 'CANCELLED' WHERE booking_id = 1;
```

---

## 📈 Performance Considerations

### Query Performance:
- Use **WHERE** clauses to filter large datasets
- Use **JOINS** for related data queries
- Create **INDEXES** on frequently searched columns
- Avoid `SELECT *` in production (specify columns)

### Example - Optimized Query:
```sql
-- Instead of
SELECT * FROM bookings WHERE user_id = 1;

-- Use
SELECT booking_id, place_id, date, status 
FROM bookings 
WHERE user_id = 1 
ORDER BY date DESC;
```

### Pagination Example:
```sql
-- Get bookings 1-10
SELECT * FROM bookings 
WHERE user_id = 1 
ORDER BY date DESC 
LIMIT 10 OFFSET 0;

-- Get bookings 11-20
SELECT * FROM bookings 
WHERE user_id = 1 
ORDER BY date DESC 
LIMIT 10 OFFSET 10;
```

---

## 📝 SQL Command Quick Reference

| Operation | Command | Example |
|-----------|---------|---------|
| **CREATE** | INSERT INTO bookings (...) VALUES (...) | `INSERT INTO bookings (user_id, place_id, date, status) VALUES (1, 3, '2025-12-25', 'CONFIRMED');` |
| **READ** | SELECT ... FROM bookings | `SELECT * FROM bookings WHERE user_id = 1;` |
| **UPDATE** | UPDATE bookings SET ... WHERE ... | `UPDATE bookings SET date = '2026-01-15' WHERE booking_id = 1;` |
| **DELETE** | DELETE FROM bookings WHERE ... | `DELETE FROM bookings WHERE booking_id = 1;` |
| **COUNT** | SELECT COUNT(*) FROM bookings | `SELECT COUNT(*) FROM bookings;` |
| **GROUP** | SELECT ... GROUP BY ... | `SELECT place_id, COUNT(*) FROM bookings GROUP BY place_id;` |
| **JOIN** | SELECT ... JOIN ... | `SELECT b.*, p.name FROM bookings b JOIN places p ON b.place_id = p.place_id;` |
| **ORDER** | SELECT ... ORDER BY ... | `SELECT * FROM bookings ORDER BY date DESC;` |
| **LIMIT** | SELECT ... LIMIT n | `SELECT * FROM bookings LIMIT 10;` |

---

## 🎯 JavaFX Application Features

### Create Booking:
```
Place ID: 3
Date: 2025-12-25
Status: CONFIRMED (auto)
→ Click "✓ CREATE BOOKING"
```

### Search Booking:
```
Booking ID: 1
→ Click "🔎 GET BOOKING DETAILS"
→ Details auto-populate
```

### Update Booking:
```
Booking ID: 1 (from search)
New Place ID: 5
New Date: 2025-12-28
→ Click "📝 UPDATE BOOKING"
```

### Delete Booking:
```
Booking ID: 1
→ Click "🗑️ DELETE BOOKING"
⚠️ Cannot be undone!
```

---

**Last Updated:** November 14, 2025  
**Application:** Local Tourism Guide v1.0  
**Table:** bookings in localtourism database
