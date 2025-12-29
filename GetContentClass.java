
import java.io.*;
import java.io.Reader;
import java.net.URL;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
/**
 *
 * @author Shanti
 */
public class GetContentClass {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception{
        // TODO code application logic here
        URL url = new URL("https://www.w3schools.com/");
        Class<?>[] types = new Class[3];
        types[0] = String.class;
        types[1] = Reader.class;
        types[2] = InputStream.class;
        Object o = url.getContent(types);
        
        System.out.println("Content: "+o.getClass().getName());
        
        if(o instanceof String){
        System.out.println(o);
       }else if(o instanceof Reader){
        System.out.println("Reader: "+o);
        InputStream in = url.openStream();
        int c;
        while((c=in.read())!=-1){
            System.out.write(c);
        }
        }else if(o instanceof InputStream){
        System.out.println(" InputStream: "+o);
        }
    }
}
