import java.net.InetAddress;
public class TestingAddressType {
    public static void main(String[] args) {
        try{
            InetAddress addr = InetAddress.getByName("ff05:0:0:0:0:0:0:101");
            if(addr.isAnyLocalAddress()){
                System.out.println(addr + " is a wildcard address");
            }else if(addr.isLinkLocalAddress()){
                System.out.println(addr + " is a link local address");  
            }else if(addr.isLoopbackAddress()){
                System.out.println(addr + " is a loopback address");
            }else if(addr.isSiteLocalAddress()){
                System.out.println(addr + " is a site local address");
            }else if(addr.isMulticastAddress()){
                if(addr.isMCGlobal()){
                    System.out.println(addr + " is a global multicast address");
                }else if(addr.isMCSiteLocal()){
                    System.out.println(addr + " is a site local multicast address");
                }else if(addr.isMCLinkLocal()){
                    System.out.println(addr + " is a link local multicast address");
                }else if(addr.isMCOrgLocal()){
                    System.out.println(addr + " is an organization local multicast address");
                }else{
                    System.out.println(addr + " is an node local multicast address");
                }
            }else{
                System.out.println(addr + " is a unicast address");
            }
        }catch(Exception ex){
            System.err.println(ex+ "porvided ip address is not found");
        }
    }
}
