import java.io.*;
import java.net.Socket;
import java.nio.Buffer;

public class WritingServer {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            OutputStream os = socket.getOutputStream();
            PrintWriter pr = new PrintWriter(os, true);

            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            pr.println("Hello from Client!");
            String response = br.readLine();
            System.out.println("Received from server: " + response);
            br.close();
            pr.close();
            socket.close();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}