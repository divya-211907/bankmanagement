package view;

import controller.AccountController;
import java.util.Scanner;

public class MainView {

    public void start() {

        Scanner sc = new Scanner(System.in);
        AccountController c = new AccountController();

        while (true) {

            System.out.println("\n=== BANK MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Delete");
            System.out.println("6. Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();
                    c.createAccount(name, bal);
                    break;

                case 2:
                    c.showAccounts();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Amount: ");
                    double d = sc.nextDouble();
                    c.deposit(id1, d);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Amount: ");
                    double w = sc.nextDouble();
                    c.withdraw(id2, w);
                    break;

                case 5:
                    System.out.print("ID: ");
                    int id3 = sc.nextInt();
                    c.delete(id3);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        MainView v = new MainView();
        v.start();
    }
}