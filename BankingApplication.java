import java.util.Scanner;

class BankAccount {
    String accountHolderName;
    int accountNumber;
    double balance;

    BankAccount(String accName, int accNo) {
        accountHolderName = accName;
        accountNumber = accNo;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount; 
            System.out.println("Deposited amount = " + amount);
        } else {
            System.out.println("Invalid Deposit");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount < balance) {
            balance = balance - amount;
            System.out.println("Withdrawn amount " + amount);
        } else {
            System.out.println("Insufficient Fund");
        }
    }

    void checkBalance() {
        System.out.println("Available Balance " + balance);
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Account HolderName");
        String name = sc.nextLine();

        System.out.println("Account Number");
        int accNumber = sc.nextInt();

        BankAccount account = new BankAccount(name, accNumber);

        int choice;

        while (true) {
            System.out.println("****BANK APPLICATION****");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("Enter your choice");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the deposit amount");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.println("Enter withdrawl amount");
                    double withdrawlAmount = sc.nextDouble();
                    account.withdraw(withdrawlAmount);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    System.out.println("Thanks for using the bank application");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice, try again");
            }
        }
    }
}
