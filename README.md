# LocalTourismGuide

JavaFX + JDBC desktop application for exploring local tourist attractions, booking transport passes, and discovering places.

## Features

- **Login & Register**: Users create accounts stored in MySQL
- **Dashboard**: View and search tourist places
- **Booking System**: Book visits to places (saved in DB)
- **Transport Pass**: Apply for local transport passes (Bus/Train/Both)
- **Admin Panel**: Add, view, and delete tourist places
- **Scene Transitions**: Seamless navigation between login, dashboard, booking, and admin screens

## Prerequisites

- **Java 17+** JDK installed
- **MySQL** server running locally (default port 3306)
- **Maven** 3.6+ (or import as Maven project in IntelliJ)

## Database Setup

1. Run the SQL script to create database and tables:
   ```bash
   mysql -u root -p < sql/create_tables.sql
   ```
   (Enter your password when prompted)

2. Update `src/main/java/database/DBConnection.java` with your MySQL credentials:
   ```java
   private static final String USER = "root";
   private static final String PASS = "yourpassword"; // <-- change this
   ```

## Project Structure

```
LocalTourismGuide/
├── pom.xml                                      # Maven config
├── README.md                                    # This file
├── sql/
│   └── create_tables.sql                       # Database schema
└── src/main/java/
    ├── application/
    │   ├── Main.java                           # IDE entry point
    │   └── AppLauncher.java                    # JavaFX Application
    ├── controller/
    │   ├── LoginController.java                # Login/auth logic
    │   ├── RegisterController.java             # Registration logic
    │   ├── DashboardController.java            # Main dashboard
    │   ├── BookingController.java              # Booking flow
    │   ├── TransportPassController.java        # Transport pass flow
    │   └── AdminController.java                # Admin place management
    ├── model/
    │   ├── User.java                           # User POJO
    │   ├── Place.java                          # Place POJO
    │   ├── Booking.java                        # Booking POJO
    │   └── TransportPass.java                  # TransportPass POJO
    └── database/
        └── DBConnection.java                   # JDBC connection pool
└── src/main/resources/
    └── view/
        ├── login.fxml                          # Login screen
        ├── register.fxml                       # Register screen
        ├── dashboard.fxml                      # Dashboard (places, search)
        ├── booking.fxml                        # Booking form
        ├── transport.fxml                      # Transport pass form
        └── admin.fxml                          # Admin place manager
```

## Running the Application

### Via Maven (command line)
```bash
cd LocalTourismGuide
mvn clean javafx:run
```

### Via IntelliJ IDEA
1. **Open project**: File → Open → select `LocalTourismGuide` folder
2. **Trust the project** (if prompted)
3. **Maven build**: Right-click `pom.xml` → Maven → Reload
4. **Run**: Right-click `application.AppLauncher` → Run (or press Shift+F10)

### Alternative: Run via Main class
```bash
mvn clean compile exec:java -Dexec.mainClass="application.AppLauncher"
```

## Database Schema

### users
- `user_id` (INT, PK, AUTO_INCREMENT)
- `name` (VARCHAR 50)
- `email` (VARCHAR 50, UNIQUE)
- `password` (VARCHAR 100)

### places
- `place_id` (INT, PK, AUTO_INCREMENT)
- `name` (VARCHAR 50)
- `location` (VARCHAR 50)
- `description` (TEXT)
- `category` (VARCHAR 30)

### bookings
- `booking_id` (INT, PK, AUTO_INCREMENT)
- `user_id` (INT, FK → users.user_id)
- `place_id` (INT, FK → places.place_id)
- `date` (DATE)
- `status` (VARCHAR 20)

### transport_pass
- `pass_id` (INT, PK, AUTO_INCREMENT)
- `user_id` (INT, FK → users.user_id)
- `type` (VARCHAR 30) — Bus, Train, Both
- `validity` (DATE)

## Usage

1. **Register**: Click "Register" on login screen; enter name, email, password
2. **Login**: Enter your email and password
3. **Dashboard**: 
   - Browse places listed in the table
   - Search by name or category
   - Click "Book Selected" to book a place (enter visit date)
   - Click "Apply Transport Pass" to get a transport pass
   - Click "Admin Panel" (if you have access) to add/delete places
4. **Logout**: Click "Logout" to return to login screen

## Troubleshooting

- **"Connection refused"**: Ensure MySQL is running (`mysql -u root -p` to test)
- **"No driver found"**: Run `mvn clean install` to download dependencies
- **FXML loading errors**: Check that FXML file paths in controllers match actual file locations
- **Compilation errors**: Ensure Java 17+ JDK is set in IntelliJ (File → Project Structure → Project)

## Team Assignment

- **Rishal** – JavaFX UI design and integration
- **Bliss** – Database schema and JDBC configuration
- **Teammate 3** – Business logic and controller functions

## Future Enhancements

- User profile and booking history page
- Hotel and restaurant recommendations
- Map integration (e.g., Google Maps API)
- Payment gateway for transport pass fees
- Email notifications
- Rating and review system for places
