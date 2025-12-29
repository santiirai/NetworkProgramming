import java.net.NetworkInterface;
import java.util.Enumeration;

public class GetterNetworkInterface {
    public static void main(String[] args) throws Exception {
        NetworkInterface ni = NetworkInterface.getByName("eth1");
        Enumeration e = ni.getInetAddresses();
        System.out.println(e);
        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }
    }
}