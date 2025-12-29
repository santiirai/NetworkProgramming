//also uses to download website
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class UseCacheExample {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.example.com/");
        URLConnection conn= url.openConnection();
        
        conn.setUseCaches(false); // Disable caching
        conn.setDoOutput(true);
        
        conn.connect();
        System.out.println("Use Caches: " + conn.getUseCaches());
        System.out.println(new Date(conn.getDate()).getTime()-new Date(0).getTime()+" ms");

        if(conn.getDoOutput()==true) {
            try(BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String line;
                while((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }   
        }else{
            System.out.println("DoOutput is false.");   
        }
    }    
}
