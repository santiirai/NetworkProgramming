import java.io.*;
import java.net.*;

public class ServerClass {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server is running... waiting for client connection.");

            Socket socket = server.accept();  // Waits for client connection
            System.out.println("Client is connected.");

            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String message = reader.readLine();
            System.out.println("Received from client: " + message);
            writer.println("Hello Client!!");

            // Close resources
            writer.close();
            socket.close();
            server.close();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
