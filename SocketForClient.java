import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class SocketForClient {
    public static void main(String[] args) throws Exception {
        try{
            Socket s = new Socket("https://www.w3schools.com/", 80);
            s.setSoTimeout(15000);
            InputStream input = s.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(input));
            String line;
            while((line=br.readLine())!=null){
                System.out.println(line);

            }
            br.close();
            s.close();
        }catch(Exception e){
            e.printStackTrace();    
        }
    }
}
