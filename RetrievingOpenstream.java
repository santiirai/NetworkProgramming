
import java.io.InputStream;
import java.net.URL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Shanti
 */

//Program to download the websites
public class RetrivingOpenstream {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws Exception{
        // TODO code application logic here
         URL url = new URL("https://www.w3schools.com/");
         InputStream in = url.openStream();
         int c;
         while((c=in.read())!=-1){
//             System.out.println(c);
             System.out.write(c);
         }
         System.out.println("null");
    }
}
