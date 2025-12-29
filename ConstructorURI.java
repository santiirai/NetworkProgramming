
import java.net.*;

public class ConstructorURI {
    public static void main(String[] args) throws Exception{
        URI uri = new URI("https://www.w3schools.com/Js/js_function_parameters.asp");
        System.out.println(uri.getPort());
        URI uri1 = new URI("https", "www.w3schools.com",null);
        System.out.println(uri1.getClass()  );
        System.out.println(uri1.getPort());
        URI uri2 = new URI("https", "www.w3schools.com","/Js/js_function_parameters.asp", null);
        System.out.println(uri2.getHost());
        URI uri3 = new URI("https", "www.w3schools.com","/Js/js_function_parameters.asp","type = object", null);
        System.out.println(uri3.getQuery());
        System.out.println(uri3.getAuthority());
        URI u = new URI("https", "user:pass", "example.com",8000, "/account", "id=20", null);
        System.out.println(u);

    }
}
