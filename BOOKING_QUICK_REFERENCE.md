# Booking CRUD - Quick Reference Card

## 🎫 BOOKING OPERATIONS SUMMARY

### Database: `localtourism.bookings`

---

## ✅ CREATE (Insert New Booking)

### JavaFX UI Path:
`Booking Management` → `➕ CREATE NEW BOOKING` → Enter Place ID & Date → `✓ CREATE BOOKING`

### SQL Command:
```sql
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES (1, 3, '2025-12-25', 'CONFIRMED');
```

### Required Fields:
- **user_id**: 1-∞ (must exist in users table)
- **place_id**: 1-12 (must exist in places table)
- **date**: YYYY-MM-DD format
- **status**: CONFIRMED (default), CANCELLED, PENDING

### ✨ Example:
```sql
-- Maria books Eiffel Tower Replica on Christmas
INSERT INTO bookings (user_id, place_id, date, status) 
VALUES (1, 3, '2025-12-25', 'CONFIRMED');
```

---

## 🔍 READ (Search & Retrieve)

### JavaFX UI Path:
`Booking Management` → `🔍 SEARCH BOOKING` → Enter Booking ID → `🔎 GET BOOKING DETAILS`

### SQL Command:
```sql
-- Get single booking
SELECT * FROM bookings WHERE booking_id = 1;

-- Get user's bookings
SELECT * FROM bookings WHERE user_id = 1;

-- With details (user name, place name)
SELECT b.booking_id, u.name, p.name, b.date, b.status
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id
WHERE b.booking_id = 1;
```

### Common Queries:
```sql
-- All bookings
SELECT * FROM bookings;

-- Bookings on specific date
SELECT * FROM bookings WHERE date = '2025-12-25';

-- Confirmed bookings only
SELECT * FROM bookings WHERE status = 'CONFIRMED';

-- Count bookings per place
SELECT place_id, COUNT(*) FROM bookings GROUP BY place_id;
```

---

## ✏️ UPDATE (Modify Booking)

### JavaFX UI Path:
1. `🔍 SEARCH BOOKING` → Load booking details
2. `✏️ UPDATE BOOKING` → Change Place ID/Date
3. `📝 UPDATE BOOKING`

### SQL Command:
```sql
-- Change date
UPDATE bookings SET date = '2025-12-26' WHERE booking_id = 1;

-- Change place
UPDATE bookings SET place_id = 5 WHERE booking_id = 1;

-- Change status
UPDATE bookings SET status = 'CANCELLED' WHERE booking_id = 1;

-- Update multiple fields
UPDATE bookings 
SET place_id = 6, date = '2025-12-28', status = 'CONFIRMED'
WHERE booking_id = 1 AND user_id = 1;
```

### Important:
⚠️ Always verify booking exists before updating  
⚠️ Include `WHERE` clause (or you update ALL rows!)

---

## 🗑️ DELETE (Remove Booking)

### JavaFX UI Path:
`Booking Management` → `🗑️ DELETE BOOKING` → Enter Booking ID → `🗑️ DELETE BOOKING`

### SQL Command:
```sql
-- Delete single booking
DELETE FROM bookings WHERE booking_id = 1;

-- Delete with verification (only user's booking)
DELETE FROM bookings WHERE booking_id = 1 AND user_id = 1;

-- Delete all user's bookings
DELETE FROM bookings WHERE user_id = 1;

-- Delete past bookings
DELETE FROM bookings WHERE date < CURDATE();
```

### ⚠️ WARNING: PERMANENT!
Once deleted, cannot be recovered!  
**Better Option:** Use soft delete:
```sql
UPDATE bookings SET status = 'CANCELLED' WHERE booking_id = 1;
```

---

## 📊 DATA AT A GLANCE

### Current Bookings (Example):
```
booking_id | user_id | place_id | date       | status
-----------|---------|----------|------------|--------
1          | 1       | 1        | 2025-12-20 | CONFIRMED
2          | 1       | 3        | 2025-12-25 | CONFIRMED
3          | 1       | 5        | 2025-12-28 | CONFIRMED
```

---

## 🎯 COMPLETE WORKFLOW

```
1. CREATE BOOKING
   Input: user_id=1, place_id=3, date='2025-12-25'
   Result: booking_id=X created
   
2. SEARCH BOOKING
   Input: booking_id=X
   Result: Place: Eiffel Tower, Date: 2025-12-25, Status: CONFIRMED
   
3. UPDATE BOOKING
   Input: booking_id=X, new place_id=7, new date='2025-12-27'
   Result: Updated successfully
   
4. DELETE BOOKING
   Input: booking_id=X
   Result: Booking removed (or set to CANCELLED)
```

---

## 💾 SQL SCRIPTS

### Create Test Data:
```sql
INSERT INTO bookings (user_id, place_id, date, status) VALUES
(1, 1, '2025-12-20', 'CONFIRMED'),
(1, 3, '2025-12-25', 'CONFIRMED'),
(1, 5, '2025-12-28', 'CONFIRMED'),
(1, 7, '2026-01-05', 'PENDING');
```

### View All with Details:
```sql
SELECT 
  b.booking_id,
  b.date,
  b.status,
  u.name AS 'User Name',
  p.name AS 'Place Name',
  p.category
FROM bookings b
JOIN users u ON b.user_id = u.user_id
JOIN places p ON b.place_id = p.place_id
ORDER BY b.date;
```

### Statistics:
```sql
SELECT 
  COUNT(*) as total_bookings,
  COUNT(CASE WHEN status='CONFIRMED' THEN 1 END) as confirmed,
  COUNT(CASE WHEN status='CANCELLED' THEN 1 END) as cancelled,
  COUNT(CASE WHEN status='PENDING' THEN 1 END) as pending
FROM bookings;
```

---

## 🔑 KEY POINTS

✅ Always use `WHERE` clause to avoid updating ALL rows  
✅ Verify data exists before operations  
✅ Use PreparedStatements in code to prevent SQL injection  
✅ Prefer soft deletes (status change) over hard deletes  
✅ Keep audit trail of important changes  
✅ Test in development before production  

---

## 📱 JavaFX Form Fields

| Field | Type | Format | Example |
|-------|------|--------|---------|
| Booking ID | Integer | 1-∞ | 1, 2, 3 |
| Place ID | Integer | 1-12 | 3, 5, 7 |
| Date | String | YYYY-MM-DD | 2025-12-25 |
| Status | String | CONFIRMED/CANCELLED/PENDING | CONFIRMED |

---

## 🚀 Quick Start

```bash
# 1. Open Booking Management in app
Click: Booking Menu → Manage Bookings

# 2. Create booking (Place 3, Dec 25)
Place ID: 3
Date: 2025-12-25
Click: ✓ CREATE BOOKING

# 3. Search the booking
Booking ID: 1
Click: 🔎 GET BOOKING DETAILS

# 4. Update to different date
New Date: 2025-12-28
Click: 📝 UPDATE BOOKING

# 5. Delete if needed
Booking ID: 1
Click: 🗑️ DELETE BOOKING
```

---

**Created:** November 14, 2025  
**For:** Local Tourism Guide v1.0  
**Database:** MySQL localtourism
