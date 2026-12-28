package expressjava.practice8.homework.apps;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> phoneBook = new HashMap<>();

    public void add(String contactName, String phone) {
        phoneBook.put(contactName, phone);
    }

    public String find(String contactName) {
        return phoneBook.getOrDefault(contactName, "Контакт не найден.");
    }

    public void print() {
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Victor", "8 029 567 89 09");
        phoneBook.add("Jake", "8 029 567 89 08");
        phoneBook.add("Yegor", "8 029 567 89 07");

        phoneBook.print();

        System.out.println(phoneBook.find("Yegor"));
        System.out.println(phoneBook.find("Mary"));

        phoneBook.add("Yegor", "8 029 567 00 11");
        System.out.println(phoneBook.find("Yegor"));
    }
}
