import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String n, String p) {
        name = n;
        phone = p;
    }
}

public class ContactBook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();

        while(true) {
            System.out.println("\n1.Add Contact  2.View Contacts  3.Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // clear input

            if(choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter phone: ");
                String phone = sc.nextLine();
                contacts.add(new Contact(name, phone));
                System.out.println("Contact saved.");
            }
            else if(choice == 2) {
                for(Contact c : contacts) {
                    System.out.println(c.name + " - " + c.phone);
                }
            }
            else if(choice == 3) {
                System.out.println("Bye!");
                break;
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
