import java.sql.*;
import java.net.http.*;
import java.io.*;
import java.util.*;

public class NewsService {
    
    private static final String API_KEY = "your_newsdata_api_key";
    
    // Get news for user's interests
    public static String getPersonalizedNews(int userId) {
        // Step 1: Get user's interests from database
        String sql = "SELECT i.name FROM interests i " +
                     "JOIN user_interests ui ON i.id = ui.interest_id " +
                     "WHERE ui.user_id = ?";
        
        String interests = "";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                interests += rs.getString("name") + ",";
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        
        // Step 2: Fetch news from API
        String apiUrl = "https://newsdata.io/api/1/news?apikey=" + API_KEY + 
                        "&q=" + interests + "&language=en";
        
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(new java.net.URI(apiUrl))
                .build();
            
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            return response.body(); // Return JSON
            
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return "{}";
        }
    }
}
