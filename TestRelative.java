
import java.net.URL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author Shanti
 */
public class TestRelative {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])throws Exception {
        URL myurl = new URL("https://www.w3schools.com/");
        URL asppage1 = new URL(myurl, "css/default.asp");
        URL asppage2 = new URL(myurl,"js/default.asp");
        System.out.println(asppage1);
        System.out.println(asppage2);
    }
}
