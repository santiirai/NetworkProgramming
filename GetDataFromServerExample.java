
import java.io.BufferedReader;
// import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class GetDataFromServerExample {
    public static void main(String[] args) throws Exception{
        URL url = new URL("https://www.w3schools.com/");
        URLConnection urlConnection = url.openConnection();
        urlConnection.connect();
        ///Eg --- 1
        // try(InputStream stream = urlConnection.getInputStream()){
        //     String line;
        //     int data = stream.read();
        //     while((data!=-1)){
        //         System.out.println((char)data);
        //     }
        // }
        //Eg --- 2
        try(BufferedReader rd = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()))){
            String line;
            while((line=rd.readLine())!=null){
                System.out.println(line);
            }
        }catch(Exception e){
            // System.out.println("Exception occured...");
            e.printStackTrace();
        }
    }
}
