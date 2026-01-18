import service.BankService;
import util.InputUtil;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        int choice;

        do {
            System.out.println("\n BANK MANAGEMENT SYSTEM");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = InputUtil.scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = InputUtil.scanner.nextInt();
                    InputUtil.scanner.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = InputUtil.scanner.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = InputUtil.scanner.nextDouble();
                    bank.createAccount(accNo, name, balance);
                    break;

                case 2:
                    if (!bank.hasAccount()) break;
                    System.out.print("Enter deposit amount: ");
                    bank.deposit(InputUtil.scanner.nextDouble());
                    break;

                case 3:
                    if (!bank.hasAccount()) break;
                    System.out.print("Enter withdrawal amount: ");
                    bank.withdraw(InputUtil.scanner.nextDouble());
                    break;

                case 4:
                    if (!bank.hasAccount()) break;
                    bank.checkBalance();
                    break;

                case 5:
                    System.out.println(" Thank you for using the bank system!");
                    break;

                default:
                    System.out.println(" Invalid choice!");
            }
        } while (choice != 5);
    }
}
