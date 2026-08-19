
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
        int choice = scan.nextInt();
        do { 
            System.out.println("1.Display Complete Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");
            System.out.println("Enter your choice: ");
             
            
        } while(choice!= 0);

        switch(choice)
        {
            case 1:
                b.displayBankDetails();
                b.displayUserDetails();
                b.displayAccountDetails();
                break;
            case 2:
                double deposit = scan.nextDouble();
                boolean depositRes = b.deposit(deposit);
                if(depositRes == true)
                {
                    System.out.println("Amount deposited successfully.");
                }
                else
                {
                    System.out.println("Invalid deposit amount.");
                }
                break;
            case 3:
                double withdraw = scan.nextDouble();
                boolean withdrawRes = b.withdraw(withdraw);
                if(withdrawRes == true)
                {
                    System.out.println("Amount withdrawn successfully.");
                }
                else
                {
                    System.out.println("Invalid withdrawal amount.");
                }
                break;
            case 4:
                double checkBalance = b.checkBalance();
                System.out.println("Current balance: " + checkBalance);
                break;
            case 5:
                String accountSummary = b.createAccountSummary();
                System.out.println(accountSummary);
                break;
            case 6:
                boolean hasMinimumBalance = b.hasMinimumBalance(balance);
                if(hasMinimumBalance == true)
                {
                    System.out.println("Minimum balance is maintained.");
                }
                else
                {
                    System.out.println("Minimum balance is not maintained.");
                }
                break;
            case 0:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        
        scan.close();
    }
}
