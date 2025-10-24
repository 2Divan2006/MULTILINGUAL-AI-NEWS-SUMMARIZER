import java.io.*;
import java.net.*;
import java.nio.file.*;

public class SimpleHTTPServer {
    private static final int PORT = 8080;
    
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("HTTP Server started on port " + PORT);
            System.out.println("Open http://localhost:" + PORT + "/frontend/signup.html in your browser");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                handleRequest(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    
    private static void handleRequest(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            
            String requestLine = in.readLine();
            if (requestLine == null) return;
            
            String[] requestParts = requestLine.split(" ");
            if (requestParts.length < 2) return;
            
            String method = requestParts[0];
            String path = requestParts[1];
            
            if (method.equals("GET")) {
                serveFile(clientSocket, path);
            }
        } catch (IOException e) {
            System.err.println("Error handling request: " + e.getMessage());
        }
    }
    
    private static void serveFile(Socket clientSocket, String path) {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            if (path.equals("/")) {
                path = "/frontend/signup.html";
            }
            
            String filePath = "." + path;
            File file = new File(filePath);
            
            if (file.exists() && file.isFile()) {
                String content = new String(Files.readAllBytes(file.toPath()));
                String contentType = getContentType(filePath);
                
                out.println("HTTP/1.1 200 OK");
                out.println("Content-Type: " + contentType);
                out.println("Content-Length: " + content.length());
                out.println();
                out.println(content);
            } else {
                out.println("HTTP/1.1 404 Not Found");
                out.println("Content-Type: text/html");
                out.println();
                out.println("<h1>404 - File Not Found</h1>");
            }
        } catch (IOException e) {
            System.err.println("Error serving file: " + e.getMessage());
        }
    }
    
    private static String getContentType(String filePath) {
        if (filePath.endsWith(".html")) return "text/html";
        if (filePath.endsWith(".css")) return "text/css";
        if (filePath.endsWith(".js")) return "application/javascript";
        if (filePath.endsWith(".json")) return "application/json";
        return "text/plain";
    }
}
