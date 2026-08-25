
class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank name: " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User Id: " + userId);
        System.out.println("User name: " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account type: " + accountType);
        System.out.println("current balance: " + balance);
    }

    String createAccountSummary() {
        String accountSummary = "Bank name: " + bankName
                + "\n user Id:" + userId
                + "\nUser name: " + userName
                + "\n account Number: " + accountNumber
                + "\n Account Type: " + accountType
                + "\ncurrent Balance: " + balance;
        return accountSummary;
    }

    boolean hasMinimumBalance(double hasMinimumBalance) {
        boolean res = false;
        if (balance >= hasMinimumBalance) {
            return true;
        }
        return res;
    }

    boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }
        return false;
    }

    double checkBalance() {
        return balance;
    }

    boolean matchesAccountNumber(long searchAcoountNumber) {
        if (this.accountNumber == searchAcoountNumber) {
            return true;
        }
        return false;
    }

    void displayCompleteDetails() {
        displayBankDetails();
        displayUserDetails();
        displayAccountDetails();
    }
}
