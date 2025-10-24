import java.sql.*;

public class UserService {
    
    // Register new user
    public static int registerUser(String email, String password) {
        String sql = "INSERT INTO users (email, password) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, email);
            ps.setString(2, password); // In real app, hash this!
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // Return user ID
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return -1;
    }
    
    // Login user
    public static int loginUser(String email, String password) {
        String sql = "SELECT id FROM users WHERE email=? AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("id"); // Return user ID
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return -1; // Login failed
    }
    
    // Save user interests
    public static void saveInterests(int userId, int[] interests) {
        String sql = "INSERT INTO user_interests (user_id, interest_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            for (int interestId : interests) {
                ps.setInt(1, userId);
                ps.setInt(2, interestId);
                ps.executeUpdate();
            }
            System.out.println("Interests saved!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
