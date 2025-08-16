import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;  // starting balance
        int choice = 0;

        while (choice != 4) {
            
            
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Your Balance: " + balance);
            } 
            
        else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                
                double deposit = sc.nextDouble();
                balance = balance + deposit;
                System.out.println("Money Deposited.");
            } 
          else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                double withdraw = sc.nextDouble();
                if (withdraw <= balance) {
                    balance = balance - withdraw;
                    System.out.println("Money Withdrawn.");
                } 
                
             else {
                    System.out.println("Insufficient Balance.");
                }
            } 
            
        else if (choice == 4) {
                System.out.println("Thank you for using ATM.");
            } 
            
            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
