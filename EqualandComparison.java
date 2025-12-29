import java.net.*;
public class EqualandComparison {
    public static void main(String[] args)  throws Exception {
        URI uri1 = new URI("https://www.youtube.com/watch?v=jRcT3mkLktg");
        URI uri2 = new URI("https://www.youtube.com/watch?v=jRcT3mkLktg");    
        if(uri1.equals(uri2)){
            System.out.println("same");

        }else{
            System.out.println("Uri not same");
        }
        int result = uri1.compareTo(uri2);
        if(result == 0){
            System.out.println("same uri");
        }else{
            System.out.println("not same");
        }
        System.out.println("String: "+uri1.toString());
        System.out.println("AsciiString: "+uri1.toASCIIString());

    }
    }
