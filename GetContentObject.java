
import java.net.URL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Shanti
 */
public class GetContentObject {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws Exception{
        // TODO code application logic here
        URL url = new URL("https://www.w3schools.com/");
        Object o = url.getContent();
        System.out.println("Canonical Name: "+o.getClass().getCanonicalName());
        System.out.println("Name: "+o.getClass().getSimpleName());
        System.out.println(o.getClass().getName());
        System.out.println(o.getClass().getClassLoader());
    }
}
