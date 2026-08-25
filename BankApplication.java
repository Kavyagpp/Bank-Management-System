
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number of accounts: ");
        int numberOfAccounts = scan.nextInt();
        scan.nextLine();

        Bank[] bankAccounts = new Bank[numberOfAccounts];

        for (int i = 0; i <= numberOfAccounts; i++) {
            String bankName = scan.nextLine();
            int userId = scan.nextInt();
            scan.nextLine();
            String userName = scan.nextLine();
            Long accountNumber = scan.nextLong();
            scan.nextLine();
            String accountType = scan.nextLine();
            double balance = scan.nextDouble();

            bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }
        int choice;

        do {
            System.out.println("1.Display Complete Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");
            System.out.println("Enter your choice: ");
            choice = scan.nextInt();

            switch (choice) {

                case 1:
                    for (int i = 0; i < numberOfAccounts; i++) {
                        bankAccounts[i].displayCompleteDetails();
                    }
                    break;

                case 2:
                    System.out.println("Enter account number: ");
                    long searchAccount = scan.nextLong();
                    scan.nextLine();
                    Bank selectedAccount = null;
                    for (int i = 0; i <= numberOfAccounts; i++) {
                        if (bankAccounts[i].matchesAccountNumber(searchAccount)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Enter amount to deposit: ");
                    double depositAmount = scan.nextDouble();
                    boolean depositRes = selectedAccount.deposit(depositAmount);

                    if (depositRes == true) {
                        System.out.println("Amount deposited successfully.");
                        System.out.println("Updated balance: " + selectedAccount.checkBalance());
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    selectedAccount.checkBalance();
                    break;

                case 3:
                    System.out.println("Enter account number: ");
                    searchAccount = scan.nextLong();
                    scan.nextLine();
                    selectedAccount = null;
                    for (int i = 0; i <= numberOfAccounts; i++) {
                        if (bankAccounts[i].matchesAccountNumber(searchAccount)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Enter amount to withdraw: ");
                    double withdrawAmount = scan.nextDouble();

                    boolean withdrawRes = selectedAccount.withdraw(withdrawAmount);
                    if (withdrawRes == true) {
                        System.out.println("Amount withdrawn successfully.");
                        System.out.println("Updated balance: " + selectedAccount.checkBalance());
                    } else {
                        System.out.println("Invalid withdrawal amount.");
                    }
                    break;
                case 4:
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scan.nextLong();
                    scan.nextLine();
                    selectedAccount = null;
                    for (int i = 0; i <= numberOfAccounts; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    double checkBalance = selectedAccount.checkBalance();
                    System.out.println("Current balance: " + checkBalance);
                    break;

                case 5:
                    System.out.println("Enter account number: ");
                    selectedAccountNumber = scan.nextLong();
                    scan.nextLine();
                    selectedAccount = null;
                    for (int i = 0; i <= numberOfAccounts; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    String accountSummary = selectedAccount.createAccountSummary();
                    System.out.println(accountSummary);
                    break;
                case 6:
                    System.out.println("Enter account number: ");
                    selectedAccountNumber = scan.nextLong();
                    scan.nextLine();
                    selectedAccount = null;
                    for (int i = 0; i <= numberOfAccounts; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    double minimumBalance = selectedAccount.checkBalance();
                    boolean hasMinimumBalance = selectedAccount.hasMinimumBalance(minimumBalance);

                    if (hasMinimumBalance == true) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scan.close();
    }
}
