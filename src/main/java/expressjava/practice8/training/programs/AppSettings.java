package expressjava.practice8.training.programs;

import java.util.HashMap;
import java.util.Map;

public class AppSettings {
    private final Map<String, String> appSettings = new HashMap<>();

    public void set(String settingName, String settingValue) {
        appSettings.put(settingName, settingValue);
    }

    public String get(String settingName) {
        return appSettings.get(settingName);
    }

    public static void main(String[] args) {
        AppSettings appSettings = new AppSettings();

        appSettings.set("theme", "light");
        appSettings.set("language", "en");

        appSettings.set("theme", "dark");

        System.out.println(appSettings.get("theme")); //dark
        System.out.println(appSettings.get("language")); //en
        System.out.println(appSettings.get("version")); //null
    }
}
