
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String bankName = scan.nextLine();
        int userId = scan.nextInt();
        scan.nextLine();
        String userName = scan.nextLine();
        Long accountNumber = scan.nextLong();
        scan.nextLine();
        String accountType = scan.nextLine();
        double balance = scan.nextDouble();

        Bank b = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        b.displayBankDetails();
        b.displayUserDetails();
        b.displayAccountDetails();
        b.createAccountSummary();
        b.hasMinimumBalance(balance);

        boolean res = b.hasMinimumBalance(balance);
        if (res == true) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }
        scan.close();
    }
}
