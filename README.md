# Online Guest Reservation System (Java Swing Desktop App)

## Technologies
- Java 8+
- Swing (UI)
- MySQL 8.0+
- JDBC (mysql-connector-java-8.0.33.jar)

## Setup Instructions

### 1. MySQL Database Setup
```bash
# Install MySQL if not installed (Windows: Download from mysql.com)
# Create database
mysql -u root -p
CREATE DATABASE hotel_reservation;
USE hotel_reservation;

# Run schema
source OnlineGuestReservationSystem/database/schema.sql
```

### 2. Download JDBC Driver
Download `mysql-connector-java-8.0.33.jar` from https://dev.mysql.com/downloads/connector/j/  
Place in `lib/` folder:
```
mkdir lib
# Copy jar to C:/Users/dell/Desktop/OnlineGuestReservationSystem/lib/
```

### 3. Update DB Config
Edit `resources/config.properties` with your MySQL credentials:
```
db.url=jdbc:mysql://localhost:3306/hotel_reservation
db.username=root
db.password=yourpassword
```

### 4. Compile & Run
```bash
cd OnlineGuestReservationSystem
javac -cp "lib/mysql-connector-java-8.0.33.jar" -d classes src/main/*.java src/main/*/*.java src/main/*/*/*.java
java -cp "lib/mysql-connector-java-8.0.33.jar;classes" main.App
```

## Features
- User: Register/Login, Book rooms, View/Cancel bookings
- Admin: Manage rooms/users, View all bookings (admin/admin)

## Sample Data
- Admin: email=admin@example.com, password=admin
- User: email=user@example.com, password=123
- Rooms: Single/Double/Deluxe available

## Project Structure
```
src/main/
├── App.java
├── model/ (User, Room, Reservation)
├── dao/ (DBConnection, DAOs)
├── service/ (AuthService, BookingService)
├── ui/ (Forms/Panels)
└── utils/
database/schema.sql
resources/config.properties
lib/ (JDBC jar)
```

