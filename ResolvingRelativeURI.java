import java.net.URI;

public class ResolvingRelativeURI {
    public static void main(String[] args) {
        URI uri = URI.create("https://ui.shadcn.com");
        URI relativeUri = URI.create("/default.asp");
        URI res = uri.resolve(relativeUri);
        System.out.println("Relative URI: "+ res);
    }
}
