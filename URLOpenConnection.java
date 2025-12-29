
import java.io.*;
import java.net.URL;
import java.net.URLConnection;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Shanti
 */
public class URLOpenConnection {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws Exception{
        // TODO code application logic here
        URL url = new URL("https://www.w3schools.com/");
        URLConnection openConnection = url.openConnection();
        InputStream in = openConnection.getInputStream();
        int c;
        while((c=in.read())!=-1){
            System.out.write(c);
            System.out.println(c);
        }
    }
}
