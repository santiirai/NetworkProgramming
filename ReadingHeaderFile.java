import java.net.URL;
import java.net.URLConnection;

public class ReadingHeaderFile {
    public static void main(String[] args)throws Exception {
        URL url = new URL("https://www.tutorialspoint.com/");
        URLConnection connection = url.openConnection();
        System.out.println("content-type: " + connection.getContentType());
        if(uc.getContentLength() != -1){
            System.out.println("content-length: " + connection.getContentLength());
        }else if(uc.getDate()!=0){
            System.out.println("getData: " + connection.getDate());
    }
   }
}
