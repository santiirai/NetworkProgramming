import java.io.*;
import java.net.InetAddress;
public class webserverlogfile{
    public static void main(String[] args) throws Exception{
              FileInputStream fin = new FileInputStream("www.google.com");
              InputStreamReader ed = new InputStreamReader(fin);
              BufferedReader breader= new BufferReader(rd);
        try{
              for(String entry = breader.readLine(); entry!=null; entry.equals(breader.readLine()){
                   int d = entry.indexOf(ch: '');
                   String ip = entry.substring(0, d);
                   String  theTest = entry.substring(d);
                   InetAddress address = InetAddress.getLocalHost();
                   System.out.println("address" + address + theTest);
           }  
           
      }catch(Exception e){
                   
          }
   }
}