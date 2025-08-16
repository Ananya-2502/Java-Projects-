import java.io.*;
import java.util.*;

public class ExpenseTracker {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int choice;
        System.out.println();
        do {
            
            System.out.println("--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter description: ");
                
                String desc = sc.nextLine();
                System.out.print("Enter amount: ");
                //String amt = sc.nextLine();
                float amt = sc.nextFloat();

                FileWriter fw = new FileWriter("expenses.txt", true);
                fw.write(desc + " - Rs." + amt + "\n");
                fw.close();
                System.out.println("Expense saved!");
            } else if (choice == 2) {
                File file = new File("expenses.txt");
                if (file.exists()) {
                    BufferedReader br = new BufferedReader(new FileReader(file));
                    String line;
                    System.out.println("\nYour Expenses:");
                    
                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }
                    br.close();
                } 
                
             else {
                    System.out.println("No expenses found.");
                }
            }
        } while (choice != 3);
        sc.close();
    }
}
