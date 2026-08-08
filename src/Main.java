import org.test.controller.UrlShortnerController;

public class Main {
    public static void main(String[] args) {
        UrlShortnerController controller = new UrlShortnerController();
        int userId = controller.creteUser("Subham","Whitefiled" ,"29");
        controller.addUrl(userId,"urlcode" ,"http://www.google.com");
        System.out.println(controller.getLongUrl("urlcode"));
        System.out.println( controller.getAllUrlWithUrlId(userId));
    }
}