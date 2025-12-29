
import java.net.URL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Shanti
 */
public class urlmethod {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws Exception{
        // TODO code application logic here
//        URL url = new URL("https://https://www.w3schools.com/");
        URL url = new URL("https", "www.w3schools.com", 80, "/css/default.asp", null);

//        System.out.println("url.getAuthority());
//        System.out.println(url.getContent());
//        System.out.println(url.getFile());
        System.out.println("Host: "+url.getHost());
        System.out.println("Portt: "+url.getPort());
        System.out.println("Protocol: "+url.getProtocol());
        System.out.println("Auth "+url.getAuthority());
        System.out.println("File "+url.getFile());
        System.out.println("Path "+url.getPath());
    }
}
