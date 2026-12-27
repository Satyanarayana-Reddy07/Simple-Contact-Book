import java.util.ArrayList;
import java.util.Scanner;

public class ContactBook {

    static class Contact {
        String name, phone, email;

        Contact(String name, String phone, String email) {
            this.name = name;
            this.phone = phone;
            this.email = email;
        }

        public String toString() {
            return name + " | " + phone + " | " + email;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Contact> contacts = new ArrayList<>();

    static String ask(String question) {
        System.out.print(question);
        return sc.nextLine().trim();
    }

    
    static String askValid(String question, String pattern, String error) {
        while (true) {
            String value = ask(question);
            if (value.matches(pattern)) {
                return value;
            }
            System.out.println(error);
        }
    }

    static void addContact() {
        String name = askValid("Name: ", ".+", "Name cannot be empty.");
        String phone = askValid("Phone: ", "\\d{10}", "Enter a 10 digit number.");
        String email = askValid("Email: ", "[^@\\s]+@[^@\\s]+\\.[^@\\s]+", "Enter a valid email.");
        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact saved.");
    }

    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts yet.");
            return;
        }
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    static void searchContacts() {
        String key = ask("Search name: ").toLowerCase();
        boolean found = false;
        for (Contact c : contacts) {
            if (c.name.toLowerCase().contains(key)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching contact.");
        }
    }

    static void deleteContact() {
        viewContacts();
        if (contacts.isEmpty()) {
            return;
        }
        try {
            int number = Integer.parseInt(ask("Number to delete: "));
            Contact removed = contacts.remove(number - 1);
            System.out.println("Deleted: " + removed.name);
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Invalid number. Nothing deleted.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Contact Book =====");
            System.out.println("1. Add  2. View  3. Search  4. Delete  0. Exit");
            switch (ask("Choice: ")) {
                case "1": addContact(); break;
                case "2": viewContacts(); break;
                case "3": searchContacts(); break;
                case "4": deleteContact(); break;
                case "0": System.out.println("Bye!"); return;
                default: System.out.println("Enter 0 to 4.");
            }
        }
    }
}
