import java.util.HashMap;
import java.util.Scanner;

public class ContactHash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, String> contacts = new HashMap<>();

        while(true) {
            System.out.println("\n1.Add Contact  2.View Contacts  3.Search Contact  4.Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if(choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter phone: ");
                String phone = sc.nextLine();
                contacts.put(name, phone);
                System.out.println("Contact saved ");
            }
            
            
         else if(choice == 2) {
                for(String name : contacts.keySet()) {
                    System.out.println(name + " - " + contacts.get(name));
                }
            }
            
            else if(choice == 3) {
                System.out.print("Enter name to search: ");
                String name = sc.nextLine();
                if(contacts.containsKey(name)) {
                    System.out.println(name + " - " + contacts.get(name));
                } 
                
             else {
                    System.out.println("Not found ");
                }
            }
            
            else if(choice == 4) {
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
