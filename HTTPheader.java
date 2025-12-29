import java.net.URL;
import java.net.URLConnection;

public class HTTPheader {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.tutorialspoint.com/");
        URLConnection connection = url.openConnection();
    }
}
