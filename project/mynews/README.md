# MyNews Application

A personalized news application built with Java backend and HTML frontend.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- PostgreSQL database

## Setup Instructions

### 1. Database Setup

1. Install PostgreSQL
2. Create a database named `mynews`
3. Run the SQL script to create tables:
   ```sql
   \i backend/init.sql
   ```

### 2. Database Configuration

Update the database connection details in `backend/DBConnection.java`:
- DB_URL: `jdbc:postgresql://localhost:5432/mynews`
- DB_USER: Your PostgreSQL username
- DB_PASSWORD: Your PostgreSQL password

### 3. News API Configuration

Update the API key in `backend/NewsService.java`:
- Replace `"your_newsdata_api_key"` with your actual NewsData.io API key
- Get a free API key at: https://newsdata.io/

### 4. Build and Run

```bash
# Navigate to the project directory
cd mynews

# Compile the application
mvn compile

# Run the application
mvn exec:java
```

### 5. Access the Application

Open the HTML files in your browser:
- `frontend/signup.html` - User registration
- `frontend/interests.html` - Interest selection
- `frontend/news.html` - Personalized news feed

## Project Structure

```
mynews/
├── backend/
│   ├── NewsApp.java          # Main application class
│   ├── NewsService.java      # News API integration
│   ├── UserService.java      # User management
│   ├── DBConnection.java     # Database connection
│   └── init.sql             # Database schema
├── frontend/
│   ├── signup.html          # User registration page
│   ├── interests.html       # Interest selection page
│   └── news.html           # News display page
└── pom.xml                 # Maven configuration
```

## Features

- User registration and authentication
- Interest-based news personalization
- Real-time news fetching from NewsData.io API
- Responsive web interface
- PostgreSQL database integration

## Notes

- This is a simplified version for demonstration purposes
- In production, implement proper password hashing
- Add proper error handling and logging
- Implement proper HTTP server instead of console application
- Add input validation and security measures
