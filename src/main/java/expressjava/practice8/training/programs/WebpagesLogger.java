package expressjava.practice8.training.programs;

import java.util.HashSet;
import java.util.Set;

public class WebpagesLogger {
    private final Set<String> webpages = new HashSet<>();
    private int totalVisits;

    public void add(String webpage) {
        webpages.add(webpage);
        totalVisits++;
    }

    public int getTotalVisits() {
        return totalVisits;
    }

    public int getUniquePageCount() {
        return webpages.size();
    }

    public static void main(String[] args) {
        WebpagesLogger webpagesLogger = new WebpagesLogger();

        webpagesLogger.add("/home");
        webpagesLogger.add("/about");
        webpagesLogger.add("/home");

        System.out.println(webpagesLogger.getTotalVisits());
        System.out.println(webpagesLogger.getUniquePageCount());
    }
}
