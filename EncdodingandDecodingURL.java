import java.net.*;
import java.net.URLEncoder;

public class EncdodingandDecodingURL {
    public static void main(String[] args) throws Exception{
        String text = "Hello@Text123";
        String encode = URLEncoder.encode(text, "UTF-8");
        System.out.println("Encode Text: " + encode);
        System.out.println("Decode Text: "+URLDecoder.decode(encode, "UTF-8"));
        String ram = "Hello@Rammmi";
        System.out.println(URLEncoder.encode(ram, "Utf-8"));
        
    }
}
