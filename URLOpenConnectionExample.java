import java.net.URL;
import java.net.URLConnection;
import java.sql.Date;

public class URLOpenConnectionExample {
    public static void main(String[] args)throws Exception {
        URL url = new URL("https://www.tutorialspoint.com/");
        URLConnection conn = url.openConnection();
        conn.connect();
        System.out.println("Connection...");
        System.out.println(new Date(conn.getDate()));  
        if(conn.getDoInput()==true){
            System.out.println("DoInput: "+conn.getDoInput());
        }
    }
}
