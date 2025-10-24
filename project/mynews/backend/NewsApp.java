import java.sql.*;
import java.net.http.*;
import java.io.*;
import java.util.*;

public class NewsApp {
    
    public static void main(String[] args) {
        // Simple HTTP server simulation
        System.out.println("Starting MyNews Application...");
        
        // Test database connection
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
        
        // Test user registration
        int userId = UserService.registerUser("test@example.com", "password123");
        if (userId > 0) {
            System.out.println("User registered with ID: " + userId);
            
            // Test interest saving
            int[] interests = {1, 2}; // Technology and Sports
            UserService.saveInterests(userId, interests);
            
            // Test news fetching
            String news = NewsService.getPersonalizedNews(userId);
            System.out.println("News fetched: " + news.substring(0, Math.min(100, news.length())) + "...");
        }
        
        System.out.println("Application started successfully!");
    }
}
