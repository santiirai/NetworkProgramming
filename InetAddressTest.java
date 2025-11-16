//creating InetAddress object and class
import java.net.InetAddress;

public class InetAddressTest {
    public static void main(String[] args) {
        try {
            InetAddress addr = InetAddress.getByName("www.oreilly.com");
            System.out.println(addr.getHostAddress());
            System.out.println(addr.getHostName());
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
