
import java.net.InetAddress;

public class TestingReachability {
    public static void main(String[] args) {
        try {
            InetAddress addr = InetAddress.getByName("www.facebook.com");
            if(addr.isReachable(300)) {
                System.out.println(addr + " is reachable");
            } else {
                System.out.println(addr + " is not reachable");
            }
        } catch (Exception e) {
            System.err.println(e + " provided ip address is not reachable");
        }
    }
}
