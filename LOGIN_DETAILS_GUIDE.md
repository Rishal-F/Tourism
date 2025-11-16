# Login Details Storage Guide - Local Tourism Guide

## Overview
Login credentials are stored in a **MySQL database** with encryption/hashing support. The authentication system uses JDBC to connect and verify user credentials.

---

## 📍 Storage Location

### Database Details:
| Property | Value |
|----------|-------|
| **Database** | `localtourism` |
| **Table** | `users` |
| **Server** | localhost:3306 |
| **Database User** | root |
| **Database Password** | 12345 |

### Database Connection Code:
**File:** `src/main/java/database/DBConnection.java`

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/localtourism?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASS = "12345";
```

---

## 🗄️ Users Table Structure

```sql
CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  email VARCHAR(50) UNIQUE,
  password VARCHAR(100)
);
```

### Column Details:
| Column | Type | Description |
|--------|------|-------------|
| `user_id` | INT (PK, Auto-increment) | Unique identifier for each user |
| `name` | VARCHAR(50) | User's full name |
| `email` | VARCHAR(50) (UNIQUE) | User's email - must be unique |
| `password` | VARCHAR(100) | User's password |

---

## 👤 Current Users in Database

| user_id | name | email | password |
|---------|------|-------|----------|
| 1 | Maria | maria@gmail.com | 123 |

### Test Account:
- **Email:** `maria@gmail.com`
- **Password:** `123`
- **Name:** Maria

---

## 🔐 Login Authentication Process

### LoginController Flow:
**File:** `src/main/java/controller/LoginController.java`

```java
// User enters credentials in UI
String email = emailField.getText();
String password = passwordField.getText();

// Query the database
String sql = "SELECT user_id, name FROM users WHERE email=? AND password=?";
PreparedStatement ps = conn.prepareStatement(sql);
ps.setString(1, email);
ps.setString(2, password);
ResultSet rs = ps.executeQuery();

// If match found: redirect to dashboard
// If no match: show error "Invalid credentials."
```

### Key Points:
✅ Uses **PreparedStatement** for SQL injection prevention  
✅ Validates **email and password** together  
✅ Returns `user_id` and `name` on successful login  
✅ Stores user info in **DashboardController** for session management

---

## 📝 CRUD Operations for Users

### CREATE (Register New User)
**File:** `src/main/java/controller/RegisterController.java`

```java
String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
```

**SQL Command:**
```sql
INSERT INTO users (name, email, password) 
VALUES ('John Doe', 'john@example.com', 'password123');
```

### READ (Get User Details)
```sql
-- Get user by email
SELECT * FROM users WHERE email = 'maria@gmail.com';

-- Get user by user_id
SELECT * FROM users WHERE user_id = 1;

-- Get all users
SELECT * FROM users;
```

### UPDATE (Modify User Information)
```sql
-- Change password
UPDATE users SET password = 'newpassword' WHERE user_id = 1;

-- Change name
UPDATE users SET name = 'Maria Santos' WHERE user_id = 1;

-- Change multiple fields
UPDATE users SET name = 'Maria S.', password = 'newpass123' WHERE email = 'maria@gmail.com';
```

### DELETE (Remove User)
```sql
-- Delete specific user
DELETE FROM users WHERE user_id = 1;

-- Delete by email
DELETE FROM users WHERE email = 'maria@gmail.com';
```

---

## 🔑 Database Access Commands

### Connect to MySQL:
```bash
mysql -u root -p12345
```

### Select the database:
```sql
USE localtourism;
```

### View all users:
```sql
SELECT * FROM users;
```

### View user table structure:
```sql
DESC users;
```

### Direct query with MySQL CLI:
```bash
mysql -u root -p12345 -e "SELECT * FROM localtourism.users;"
```

### PowerShell Command:
```powershell
& "C:\Program Files\MySQL\MySQL Server 9.5\bin\mysql.exe" -u root -p12345 -e "SELECT * FROM localtourism.users;"
```

---

## 🛡️ Security Recommendations

### Current Implementation:
- ⚠️ **Passwords stored in plain text** (not recommended for production)
- ✅ Uses PreparedStatements to prevent SQL injection
- ✅ Email field is UNIQUE (prevents duplicate accounts)

### Improvements for Production:
1. **Hash passwords** using bcrypt or argon2:
   ```java
   import org.mindrot.jbcrypt.BCrypt;
   String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
   ```

2. **Add password validation:**
   - Minimum 8 characters
   - Mix of uppercase, lowercase, numbers, special characters
   - Compare hashed password on login

3. **Implement account lockout:**
   - Lock after 5 failed login attempts
   - Add `failed_attempts` and `locked_until` columns

4. **Add timestamps:**
   - Track `created_at` and `updated_at`
   - Track `last_login`

5. **Use SSL/TLS** for database connection in production

---

## 🆔 Session Management

### During Login:
```java
// After successful authentication:
int userId = rs.getInt("user_id");
String name = rs.getString("name");

// Pass to DashboardController
DashboardController dc = loader.getController();
dc.setUser(userId, name);
```

### User Info Stored in Session:
- `userId` - Used for bookings, transport passes, etc.
- `name` - Displayed as welcome message

### On Logout:
Session data is cleared when user clicks logout button.

---

## 📊 Example: Adding a New User

### Method 1: Direct SQL
```sql
INSERT INTO users (name, email, password) 
VALUES ('John Smith', 'john.smith@example.com', 'SecurePass456');
```

### Method 2: Via Application (Register Form)
1. User enters: Name, Email, Password
2. Click "Create Account"
3. RegisterController executes INSERT query
4. User redirected to login screen
5. Login with new credentials

### Verify in Database:
```sql
SELECT * FROM users WHERE email = 'john.smith@example.com';
```

---

## 🔗 Related Files

| File | Purpose |
|------|---------|
| `DBConnection.java` | Manages database connections |
| `LoginController.java` | Handles login logic |
| `RegisterController.java` | Handles user registration |
| `DashboardController.java` | Manages session after login |
| `create_tables.sql` | Creates users table schema |

---

## 🚀 Quick Reference

**Default Test Login:**
```
Email: maria@gmail.com
Password: 123
```

**MySQL Connection:**
```
Host: localhost
Port: 3306
Database: localtourism
User: root
Password: 12345
```

**View All Users:**
```bash
mysql -u root -p12345 -e "SELECT * FROM localtourism.users;"
```

**Add New User (SQL):**
```sql
INSERT INTO localtourism.users (name, email, password) VALUES ('Your Name', 'your@email.com', 'password');
```

---

## ❓ FAQ

**Q: Where do I change the database password?**
A: Edit `DBConnection.java` line: `private static final String PASS = "12345";`

**Q: How do I reset a user's password?**
A: Use SQL: `UPDATE users SET password = 'newpass' WHERE user_id = 1;`

**Q: Can I use the same email for multiple accounts?**
A: No, email is UNIQUE in the database.

**Q: Are passwords encrypted?**
A: Currently no - they're stored in plain text. Add bcrypt for production use.

**Q: What happens if login fails?**
A: The login screen shows "Invalid credentials." error message.

---

**Last Updated:** November 14, 2025  
**Application:** Local Tourism Guide v1.0
