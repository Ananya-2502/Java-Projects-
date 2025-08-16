import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    Book(int i, String t, String a) {
        id = i;
        title = t;
        author = a;
    }
}

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        
        while(true) {
            System.out.println("\n1.Add Book  2.View Books  3.Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // clear enter

            if(choice == 1) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter title: ");
                String title = sc.nextLine();
                System.out.print("Enter author: ");
                String author = sc.nextLine();

                books.add(new Book(id, title, author));
                System.out.println("Book added.");
            }
            else if(choice == 2) {
                for(Book b : books) {
                    System.out.println(b.id + " " + b.title + " by " + b.author);
                }
            }
            else if(choice == 3) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice.");

            }
            sc.close();
        }
    }
}
