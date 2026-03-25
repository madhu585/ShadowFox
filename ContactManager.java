import java.util.*;
import java.util.regex.Pattern;

class Contact {

    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return "Name: " + name + " | Phone: " + phone + " | Email: " + email;
    }
}

public class ContactManager {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Contact> contacts = new ArrayList<>();

    static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    updateContact();
                    break;

                case 4:
                    deleteContact();
                    break;

                case 5:
                    searchContact();
                    break;

                case 6:
                    System.out.println("Program Closed.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addContact() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        if (!phone.matches("\\d+")) {
            System.out.println("Invalid phone number.");
            return;
        }

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.println("Contact with this phone already exists.");
                return;
            }
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (!Pattern.matches(EMAIL_REGEX, email)) {
            System.out.println("Invalid email format.");
            return;
        }

        contacts.add(new Contact(name, phone, email));

        System.out.println("Contact Added Successfully.");
    }

    static void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    static void updateContact() {

        System.out.print("Enter phone number to update: ");
        String phone = sc.nextLine();

        for (Contact c : contacts) {

            if (c.getPhone().equals(phone)) {

                System.out.print("Enter new name: ");
                c.setName(sc.nextLine());

                System.out.print("Enter new email: ");
                String email = sc.nextLine();

                if (!Pattern.matches(EMAIL_REGEX, email)) {
                    System.out.println("Invalid email format.");
                    return;
                }

                c.setEmail(email);

                System.out.println("Contact Updated.");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    static void deleteContact() {

        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();

        Iterator<Contact> iterator = contacts.iterator();

        while (iterator.hasNext()) {

            Contact c = iterator.next();

            if (c.getPhone().equals(phone)) {

                iterator.remove();
                System.out.println("Contact Deleted.");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    static void searchContact() {

        System.out.print("Enter name to search: ");
        String name = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Contact c : contacts) {

            if (c.getName().toLowerCase().contains(name)) {
                System.out.println(c);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }
}