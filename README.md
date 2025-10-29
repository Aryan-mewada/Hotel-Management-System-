# Hotel-Management-System-
A simple Java-based Hotel Management System using JDBC and MySQL. Supports room reservation, viewing reservations, updating and deleting records — all through a console menu without using prepared statements.

## ✨ Features

- Reserve a new room
- View all reservations
- Search by ID & name to get room number
- Update reservation details
- Delete reservation
- Safe exit with delay animation

---

## 🗄️ Database Structure

**Database Name**: `hotel_db`  
**Table Name**: `Reservations`

```sql
CREATE TABLE Reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(200),
    room_number INT,
    contact_number VARCHAR(15),
    reservation_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
