# Greeting Card Web Application

A web application to create and share personalized greeting cards. While this project started with Eid greetings in mind, it can also be used to send **any type of wishes or personal letters**.

The application allows users to generate **unique shareable greeting links** that can be opened by anyone to view the greeting card.


---

## Features

* **Create personalized greetings**
  Users can enter sender name, receiver name, and a custom message.

* **Generate shareable greeting links**
  Each greeting generates a unique URL that can be shared with friends and family.

* **View greeting cards**
  Anyone with the link can open the greeting and view the card.

* **Copy and share links easily**
  Users can copy the generated greeting link and send it to others.

* **Responsive mobile-friendly UI**
  The interface is designed to work smoothly on **mobile devices, tablets, and desktops**.

* **Backend-powered system**
  Built using **Java (JSP + Servlets)** with **MySQL** for persistent data storage.

---

## Project Structure

```
src/
 ├─ controller/      # Handles HTTP requests
 ├─ service/         # Business logic layer
 ├─ repository/      # Database interaction
 ├─ model/           # Entity classes (Greeting)
 ├─ jsp/             # Frontend pages (index.jsp, greeting.jsp)
 └─ webapp/
     ├─ css          # Stylesheets
     └─ js           # Frontend JavaScript
```

---

## Technology Stack

* **Frontend:** HTML, CSS, JavaScript
* **Backend:** Java (JSP + Servlets)
* **Database:** MySQL
* **Architecture:** Layered architecture (Controller → Service → Repository → Model)

---

## How It Works

1. The user enters **sender name, receiver name, and a greeting message**.
2. The backend creates a **Greeting object**.
3. The greeting is saved in the **MySQL database**.
4. A **unique shareable link** is generated.
5. The user can **copy the link** and share it with others.
6. Opening the link displays the greeting card.

---

## Setup Instructions

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Create the MySQL database

```sql
CREATE DATABASE eid_db;

CREATE TABLE greetings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sender_name VARCHAR(100),
    receiver_name VARCHAR(100),
    message TEXT,
    shareable_link VARCHAR(100)
);
```

### 3. Configure database connection

Update the database credentials in `GreetingRepository.java`:

```java
private String url = "jdbc:mysql://localhost:3306/eid_db";
private String username = "root";
private String password = "<your-password>";
```

### 4. Deploy the project

Run the application using a Java web server  **Apache Tomcat** in **Eclipse** IDE.


### 5. Open the application

Visit the homepage (`index.jsp`) and start creating greeting cards.

---

## Future Improvements

* Add **user accounts and authentication**
* Allow users to **manage their created greetings**
* Add **multiple greeting templates**
* Add **analytics to track greeting views**

---

## License

This project is open-source and intended for **learning and personal use**.
