package expressjava.practice8.training.programs;

import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> phoneBook = new HashMap<>();

    public void add(String contactName, String phone) {
        phoneBook.put(contactName, phone);
    }

    public String find(String contactName) {
        return phoneBook.getOrDefault(contactName, "Contact not found");
    }

    @Override
    public String toString() {
        return "PhoneBook{" +
                "phoneBook=" + phoneBook +
                '}';
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Victor", "+1 800 555 0199");
        phoneBook.add("Mary", "+1 800 555 0233");
        phoneBook.add("Jake", "+1 800 555 0151");

        System.out.println(phoneBook);
        System.out.println(phoneBook.find("Mary"));

        phoneBook.add("Mary", "+1 800 555 1234"); // Mary updated her phone number
        System.out.println(phoneBook.find("Mary")); // Mary's new phone number

        System.out.println(phoneBook.find("Ivan"));
    }
}
