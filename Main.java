import java.util.Scanner;

public class Main {

    private static void pauseForUser(Scanner sc) {
        System.out.print("Press Enter to continue...");
        sc.nextLine(); // consume leftover newline from numeric input
        sc.nextLine();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Accounts");
            System.out.println("5. Transfer Money");
            System.out.println("6. Show Single Account");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Account Type (1: Savings, 2: Current): ");
                    int type = sc.nextInt();

                    if (type == 1) {
                        bank.addAccount(new SavingsAccount(accNo, name, balance));
                    } else {
                        bank.addAccount(new CurrentAccount(accNo, name, balance));
                    }
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    Account acc = bank.findAccount(accNo);

                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        acc.deposit(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    acc = bank.findAccount(accNo);

                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        acc.withdraw(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    bank.displayAccounts();
                    pauseForUser(sc);
                    break;

                case 5:
                    System.out.print("Enter From Account Number: ");
                    int fromAccNo = sc.nextInt();

                    System.out.print("Enter To Account Number: ");
                    int toAccNo = sc.nextInt();

                    System.out.print("Enter amount: ");
                    double transferAmount = sc.nextDouble();

                    bank.transferMoney(fromAccNo, toAccNo, transferAmount);
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    bank.displaySingleAccount(accNo);
                    pauseForUser(sc);
                    break;

                case 7:
                    System.out.println("Thank you for using the banking system.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}