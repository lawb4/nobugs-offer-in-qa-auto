package expressjava.practice8.homework.apps;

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

        System.out.println("Общее количество посещений: " + webpagesLogger.getTotalVisits()); // 3
        System.out.println("Уникальные страницы: " + webpagesLogger.getUniquePageCount()); // 2
    }
}
