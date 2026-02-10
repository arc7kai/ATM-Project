package Atmproject;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        // 1. Setup (The "Ear" and the "Object")
        Scanner sc = new Scanner(System.in);
        Account myAccount = new Account(1213, "Duke", 1200.50, 1234);

        boolean isRunning = true; // The "Power Switch"

        // 2. The Event Loop (Runs forever until you choose Exit)
        while (isRunning) {
            System.out.println("\n=== ATM MENU ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            int choice = sc.nextInt(); // Read the user's choice

            switch (choice) {
                case 1: // User picked "Check Balance"
                    System.out.print("Enter Account Number: ");
                    int num = sc.nextInt();
                    myAccount.checkBalance(num);
                    break; // STOPS here and goes back to menu

                case 2: // User picked "Deposit"
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    myAccount.depositMoney(deposit);
                    break;

                case 3: // User picked "Withdraw"
                    System.out.print("Enter withdraw amount: ");
                    double widraw = sc.nextDouble();// 1. Read the double (amount)
                    System.out.println("Enter the ATM Pin");
                    int pin = sc.nextInt();
                    myAccount.widrawMoney(widraw, pin);// 2. Call myAccount.widrawMoney(amount)
                    break;

                case 4: // User picked "Exit"
                    System.out.println("Goodbye!");
                    isRunning = false; // FLIPS the switch off
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }
}