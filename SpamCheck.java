import java.net.*;
public class SpamCheck {
    public static String BlackHole = "sbl.spamhaus.org";

    public static void main(String[] args) {
        System.out.println(IsSpammer("www.facebook.com"));
        
    }
    private static boolean IsSpammer(String arg) {
        try {
            InetAddress addr = InetAddress.getByName(arg);
            byte[] baddr = addr.getAddress();
            String query = BlackHole;
            // reverse the IP octets and append to blacklist domain
            for (byte octet : baddr) {
                int unsignedOctet = octet < 0 ? octet + 256 : octet;
                query = unsignedOctet + "." + query;
            }
            InetAddress.getByName(query); // if this resolves → spammer
            return true;
        } catch (UnknownHostException uhe) {
            return false;
        }
    }
}
