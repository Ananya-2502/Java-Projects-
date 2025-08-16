import java.io.*;
import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        while (true) {
            System.out.println("\n--- Notes App ---");

            System.out.println("1.Write a note");
            System.out.println("2. Read notes");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            sc.nextLine(); 

            if (choice == 1) {
                System.out.print("Enter your note: ");
                String note = sc.nextLine();
                try {
                    FileWriter fw = new FileWriter(fileName, true); 

                    fw.write(note + "\n");
                    fw.close();
                    System.out.println("Note saved!");

                } 
                catch (IOException e) {
                    System.out.println("Error writing file.");
                }
            } 
            
        else if (choice == 2) {
                try {
                    FileReader fr = new FileReader(fileName);
                    BufferedReader br = new BufferedReader(fr);
                    String line;
                    System.out.println("\n--- Your Notes ---");

                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }
                    br.close();
                } 
                
                catch (IOException e) {
                    System.out.println("No notes found yet.");
                }
            } 
            
            
            else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } 
            
            
            else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
        
    }
}

