package expressjava.practice8.homework.apps;

import java.util.HashMap;
import java.util.Map;

public class AppSettings {
    private final Map<String, String> appSettings = new HashMap<>();

    public void set(String settingName, String settingValue) {
        appSettings.put(settingName, settingValue);
    }

    public String get(String settingName) {
        return appSettings.getOrDefault(settingName, "Данной настройки не существует.");
    }

    public static void main(String[] args) {
        AppSettings appSettings = new AppSettings();

        appSettings.set("language", "en");
        appSettings.set("theme", "light");

        appSettings.set("language", "ru");

        System.out.println(appSettings.get("language")); // ru
        System.out.println(appSettings.get("version")); // "Данной настройки не существует."
    }
}
