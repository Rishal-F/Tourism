# 🗂️ Project File Structure & Organization

## 📁 Complete Project Directory Tree

```
LocalTourismGuide/
├── pom.xml                          [Maven configuration]
├── README.md                        [Project overview]
│
├── 📚 Documentation Files (NEW):
├── ├── LOGIN_DETAILS_GUIDE.md       [Login system documentation]
├── ├── SQL_WORKBENCH_GUIDE.md       [MySQL Workbench setup]
├── ├── BOOKING_CRUD_GUIDE.md        [Comprehensive booking CRUD]
├── ├── BOOKING_QUICK_REFERENCE.md   [Quick SQL commands]
├── ├── BOOKING_UPDATE_DELETE_SUMMARY.md [Update/Delete overview]
├── ├── BOOKING_CODE_REFERENCE.md    [Code examples & reference]
├── ├── BOOKING_FINAL_SUMMARY.md     [Complete summary]
├── └── BOOKING_OPERATIONS_DIAGRAM.md [This file - diagrams]
│
├── sql/
│   └── create_tables.sql            [Database schema with 12 sample places]
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── application/
│   │   │   │   └── AppLauncher.java       [JavaFX entry point]
│   │   │   ├── database/
│   │   │   │   └── DBConnection.java      [MySQL connection]
│   │   │   ├── model/
│   │   │   │   ├── User.java             [User POJO]
│   │   │   │   ├── Place.java            [Place POJO]
│   │   │   │   ├── Booking.java          [Booking POJO]
│   │   │   │   └── TransportPass.java    [Transport Pass POJO]
│   │   │   └── controller/
│   │   │       ├── LoginController.java          [Login logic]
│   │   │       ├── RegisterController.java       [Registration logic]
│   │   │       ├── DashboardController.java      [Main dashboard]
│   │   │       ├── BookingController.java        [Booking CRUD] ⭐ ENHANCED
│   │   │       ├── TransportPassController.java  [Transport pass logic]
│   │   │       └── AdminController.java          [Admin panel]
│   │   └── resources/
│   │       ├── styles/
│   │       │   └── styles.css              [Application styling]
│   │       └── view/
│   │           ├── login.fxml              [Login screen]
│   │           ├── register.fxml           [Registration screen]
│   │           ├── dashboard.fxml          [Main dashboard]
│   │           ├── booking.fxml            [Booking management] ⭐ UPDATED
│   │           ├── transport.fxml          [Transport pass]
│   │           └── admin.fxml              [Admin panel]
│   └── test/
│       └── (test files here when added)
│
└── target/
    └── (compiled output)
```

---

## 🔄 Booking System - Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                     USER INTERFACE (FXML)                       │
│                      booking.fxml                               │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  ➕ CREATE NEW BOOKING                                  │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ Place ID: [___3___]                                     │   │
│  │ Date: [___2025-12-25___]                                │   │
│  │ [✓ CREATE BOOKING] → handleConfirm()                   │   │
│  └─────────────────────────────────────────────────────────┘   │
│                            ↓                                    │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  🔍 SEARCH BOOKING                                      │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ Booking ID: [___1___]                                   │   │
│  │ [🔎 GET BOOKING DETAILS] → handleGetBooking()          │   │
│  │ (Populates Place ID & Date fields above)                │   │
│  └─────────────────────────────────────────────────────────┘   │
│                            ↓                                    │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  ✏️ UPDATE BOOKING                                      │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ Booking ID: [___1___]  (from search)                    │   │
│  │ New Place: [___7___]   New Date: [___2025-12-28___]    │   │
│  │ [📝 UPDATE BOOKING] → handleUpdateBooking()            │   │
│  └─────────────────────────────────────────────────────────┘   │
│                            ↓                                    │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  🗑️ DELETE BOOKING                                      │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ Booking ID: [___1___]                                   │   │
│  │ ⚠️ WARNING: Cannot be undone!                            │   │
│  │ [🗑️ DELETE BOOKING] → handleDeleteBooking()            │   │
│  └─────────────────────────────────────────────────────────┘   │
│                                                                 │
│  Message: [✓ Operation successful!]                            │
└─────────────────────────────────────────────────────────────────┘
         ↓
┌─────────────────────────────────────────────────────────────────┐
│              CONTROLLER LAYER (Java)                            │
│            BookingController.java                               │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  handleConfirm()          → INSERT INTO bookings VALUES (...)   │
│  handleGetBooking()       → SELECT * FROM bookings WHERE...     │
│  handleUpdateBooking()    → UPDATE bookings SET... WHERE...     │
│  handleDeleteBooking()    → DELETE FROM bookings WHERE...       │
│                                                                 │
│  ✅ Security Features:                                          │
│  • PreparedStatements (SQL injection prevention)               │
│  • User verification (AND user_id = ?)                         │
│  • Input validation (date format, ID format)                   │
│  • Error handling (try-catch blocks)                           │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
         ↓
┌─────────────────────────────────────────────────────────────────┐
│              DATABASE CONNECTION LAYER                          │
│            DBConnection.java                                    │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  Connection URL: jdbc:mysql://localhost:3306/localtourism      │
│  Username: root                                                 │
│  Password: 12345                                                │
│  Driver: com.mysql.cj.jdbc.Driver                              │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
         ↓
┌─────────────────────────────────────────────────────────────────┐
│              MYSQL DATABASE                                     │
│            localtourism.bookings                                │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  booking_id (PK) | user_id (FK) | place_id (FK) | date | status│
│  ───────────────────────────────────────────────────────────────│
│        1         |       1       |       3      | 2025-12-25 │  │
│        2         |       1       |       1      | 2025-12-20 │  │
│        3         |       1       |       5      | 2025-12-28 │  │
│                                                                 │
│  Other Tables:                                                  │
│  • users (1 Maria)                                              │
│  • places (12 attractions)                                      │
│  • transport_pass (transport passes)                            │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📊 CRUD Operations - Method Mapping

```
┌──────────────────────────────────────────────────────────────────┐
│                    BOOKING OPERATIONS                            │
├──────────────────────────────────────────────────────────────────┤
│                                                                  │
│  CREATE (INSERT)                                                 │
│  ───────────────────────────────────────────────────────────────  │
│  Method:     handleConfirm()                                    │
│  UI Section: ➕ CREATE NEW BOOKING                              │
│  Input:      placeIdField, dateField                            │
│  SQL:        INSERT INTO bookings (user_id, place_id, date,     │
│              status) VALUES (?, ?, ?, 'CONFIRMED')              │
│  Validation: Place ID format, Date format (YYYY-MM-DD)          │
│  Response:   "✓ Booking confirmed!"                             │
│                                                                  │
│  READ (SELECT)                                                   │
│  ───────────────────────────────────────────────────────────────  │
│  Method:     handleGetBooking()                                 │
│  UI Section: 🔍 SEARCH BOOKING                                  │
│  Input:      bookingIdField                                     │
│  SQL:        SELECT place_id, date, status FROM bookings        │
│              WHERE booking_id = ? AND user_id = ?               │
│  Validation: Booking ID format, Booking exists, User owns it    │
│  Response:   Auto-populate placeIdField & dateField             │
│              "✓ Booking found: CONFIRMED"                       │
│                                                                  │
│  UPDATE (MODIFY)                                                 │
│  ───────────────────────────────────────────────────────────────  │
│  Method:     handleUpdateBooking()                              │
│  UI Section: ✏️ UPDATE BOOKING                                  │
│  Input:      bookingIdField, placeIdField, dateField            │
│  SQL:        UPDATE bookings SET place_id = ?, date = ?         │
│              WHERE booking_id = ? AND user_id = ?               │
│  Validation: Booking ID, Place ID, Date format, User owns it    │
│  Response:   "✓ Booking updated successfully!"                  │
│                                                                  │
│  DELETE (REMOVE)                                                 │
│  ───────────────────────────────────────────────────────────────  │
│  Method:     handleDeleteBooking()                              │
│  UI Section: 🗑️ DELETE BOOKING                                  │
│  Input:      bookingIdField                                     │
│  SQL:        DELETE FROM bookings                               │
│              WHERE booking_id = ? AND user_id = ?               │
│  Validation: Booking ID format, Booking exists, User owns it    │
│  Warning:    "⚠️ This action cannot be undone!"                 │
│  Response:   "✓ Booking deleted successfully!"                  │
│                                                                  │
└──────────────────────────────────────────────────────────────────┘
```

---

## 🔐 Security Validation Flow

```
┌─────────────────────────────────────────────────────────────┐
│            USER INPUT                                       │
│  bookingIdField / placeIdField / dateField                  │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  INPUT VALIDATION                                           │
│                                                             │
│  ✓ Empty field check                                        │
│  ✓ NumberFormatException → ID validation                   │
│  ✓ DateTimeParseException → Date format (YYYY-MM-DD)       │
│  ✓ parseInt() → Convert string to integer                  │
│  ✓ LocalDate.parse() → Validate date                       │
│                                                             │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  PREPARED STATEMENT (SQL Injection Prevention)              │
│                                                             │
│  Parameter 1: userId (from session, not user input)         │
│  Parameter 2: placeId (validated integer)                   │
│  Parameter 3: date (validated LocalDate)                    │
│  Parameter 4: bookingId (validated integer)                 │
│                                                             │
│  PreparedStatement ps = conn.prepareStatement(sql);         │
│  ps.setInt(1, userId);                                      │
│  ps.setInt(2, placeId);                                     │
│  ps.setDate(3, java.sql.Date.valueOf(date));                │
│  ps.setInt(4, bookingId);                                   │
│  ps.executeQuery();                                         │
│                                                             │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  USER VERIFICATION                                          │
│                                                             │
│  WHERE user_id = ?  ← Ensures user can only modify          │
│                       their own bookings                    │
│                                                             │
│  Example:                                                   │
│  User 1 (Maria) cannot modify User 2's bookings             │
│  User 1 can only read/update/delete WHERE user_id = 1       │
│                                                             │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  DATABASE CONSTRAINTS                                       │
│                                                             │
│  ✓ user_id FOREIGN KEY → must exist in users table          │
│  ✓ place_id FOREIGN KEY → must exist in places table        │
│  ✓ date NOT NULL → cannot be empty                          │
│  ✓ booking_id PRIMARY KEY → unique identifier               │
│  ✓ booking_id AUTO_INCREMENT → automatic ID assignment      │
│                                                             │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  EXECUTION & ERROR HANDLING                                 │
│                                                             │
│  try {                                                      │
│    ps.executeUpdate();                                      │
│  } catch (SQLException ex) {                                │
│    messageLabel.setText("Error: " + ex.getMessage());       │
│  } finally {                                                │
│    ps.close(); (auto-closed in try-with-resources)          │
│  }                                                          │
│                                                             │
└────────────────────┬────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────────┐
│  RESPONSE TO USER                                           │
│                                                             │
│  Success: "✓ Operation completed!"                          │
│  Error:   "Error: [specific error message]"                 │
│                                                             │
│  UI Updated: messageLabel.setText(...)                      │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## 🎯 Testing Workflow - Complete Cycle

```
START
  │
  ↓
┌─────────────────────────────┐
│ 1. LAUNCH APPLICATION       │
│                             │
│ mvn clean javafx:run        │
│                             │
│ Expected: Login window      │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 2. LOGIN                    │
│                             │
│ Email: maria@gmail.com      │
│ Password: 123               │
│                             │
│ Expected: Dashboard shown   │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 3. NAVIGATE TO BOOKING      │
│                             │
│ Click: "Book Selected"      │
│        (or similar)         │
│                             │
│ Expected: Booking panel     │
│           with sections     │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 4. CREATE TEST BOOKING      │
│                             │
│ Place ID: 3 (Eiffel Tower)  │
│ Date: 2025-12-25            │
│ Click: ✓ CREATE BOOKING     │
│                             │
│ Expected: "✓ Booking        │
│           confirmed!"        │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 5. SEARCH BOOKING           │
│                             │
│ Booking ID: 1 (auto-gen)    │
│ Click: 🔎 GET DETAILS       │
│                             │
│ Expected: Fields populate   │
│ Place: 3                    │
│ Date: 2025-12-25            │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 6. UPDATE BOOKING           │
│                             │
│ New Place: 7 (Botanical)    │
│ New Date: 2025-12-28        │
│ Click: 📝 UPDATE BOOKING    │
│                             │
│ Expected: "✓ Booking        │
│           updated!"          │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 7. VERIFY IN DATABASE       │
│                             │
│ Open: MySQL Workbench       │
│ Query: SELECT * FROM        │
│   bookings WHERE            │
│   booking_id = 1;           │
│                             │
│ Expected: Place=7, Date=    │
│           2025-12-28        │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 8. DELETE BOOKING           │
│                             │
│ Booking ID: 1               │
│ Click: 🗑️ DELETE BOOKING    │
│                             │
│ Expected: "✓ Booking        │
│           deleted!"          │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ 9. FINAL VERIFICATION       │
│                             │
│ Query: SELECT * FROM        │
│   bookings WHERE            │
│   booking_id = 1;           │
│                             │
│ Expected: (empty result)    │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ ✅ ALL TESTS PASSED!         │
│                             │
│ CRUD Working Successfully   │
└─────────────────────────────┘
```

---

## 📋 Documentation Map

```
┌─────────────────────────────────────────────────────────────┐
│         DOCUMENTATION ORGANIZATION                          │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  For Developers/DBAs:                                       │
│  ├─ BOOKING_CRUD_GUIDE.md (Main reference)                │
│  ├─ BOOKING_CODE_REFERENCE.md (Code examples)             │
│  ├─ BOOKING_QUICK_REFERENCE.md (SQL cheat sheet)          │
│  └─ SQL_WORKBENCH_GUIDE.md (Database GUI)                 │
│                                                             │
│  For Project Managers/Stakeholders:                         │
│  ├─ BOOKING_FINAL_SUMMARY.md (Overview)                   │
│  ├─ BOOKING_UPDATE_DELETE_SUMMARY.md (Features)           │
│  └─ README.md (Project overview)                          │
│                                                             │
│  For System Administrators:                                 │
│  ├─ LOGIN_DETAILS_GUIDE.md (Auth system)                  │
│  ├─ SQL_WORKBENCH_GUIDE.md (Database access)             │
│  └─ pom.xml (Dependencies)                                │
│                                                             │
│  For End Users:                                             │
│  ├─ Application UI (self-explanatory)                      │
│  ├─ Buttons & tooltips (in-app help)                      │
│  └─ Error messages (user-friendly)                         │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔄 Integration Points

```
BookingController
  ├─ Imports from:
  │  ├─ database.DBConnection (connection pool)
  │  ├─ javafx.* (UI components)
  │  └─ java.sql.* (database operations)
  │
  ├─ Interacts with:
  │  ├─ booking.fxml (UI definition)
  │  ├─ DashboardController (navigation)
  │  └─ localtourism.bookings (database table)
  │
  └─ Methods exposed to:
     ├─ handleConfirm() → [✓ CREATE BOOKING]
     ├─ handleGetBooking() → [🔎 GET DETAILS]
     ├─ handleUpdateBooking() → [📝 UPDATE]
     └─ handleDeleteBooking() → [🗑️ DELETE]
```

---

**Created:** November 14, 2025  
**Version:** 1.0  
**Application:** Local Tourism Guide  
**Last Section:** Operations Diagram
