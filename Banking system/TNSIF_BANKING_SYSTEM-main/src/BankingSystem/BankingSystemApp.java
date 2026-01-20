package BankingSystem;

import java.util.Scanner;

public class BankingSystemApp {

    public static void main(String[] args) {
        BankingService service = new BankingServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
            \n--- BANKING SYSTEM ---
            1. Add Customer
            2. Add Account
            3. Deposit
            4. Withdraw
            5. Reverse Last Transaction
            6. View Account Balance
            7. Exit
            """);

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Address: ");
                    String addr = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    service.addCustomer(new Customer(cid, name, addr, contact));
                    System.out.println("Customer added!");
                }

                case 2 -> {
                    System.out.print("Account ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Type: ");
                    String type = sc.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();
                    service.addAccount(new Account(aid, cid, type, bal));
                    System.out.println("Account added!");
                }

                case 3 -> {
                    System.out.print("Account ID: ");
                    service.addTransaction(sc.nextInt(), "Deposit", sc.nextDouble());
                }

                case 4 -> {
                    System.out.print("Account ID: ");
                    service.addTransaction(sc.nextInt(), "Withdraw", sc.nextDouble());
                }

                case 5 -> {
                    System.out.print("Account ID: ");
                    service.reverseLastTransaction(sc.nextInt());
                }

                case 6 -> {
                    System.out.print("Account ID: ");
                    Account acc = service.findAccountById(sc.nextInt());
                    System.out.println(acc);
                }

                case 7 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
            }
        }
    }
}

