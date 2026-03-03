
import java.util.Scanner;

class Bank
{
    double balance;
    String accountHolderName;

    Bank()
    {
        balance = 500.0;
        accountHolderName = "Unknown";
        System.out.println("Welcome to the Bank XYZ...");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the account holder name: ");  
        accountHolderName = scanner.nextLine();

    }

    Bank(String accountHolderName)
    {
        balance = 500.0;
        this.accountHolderName = accountHolderName;
        System.out.println("Welcome to the Bank XYZ...");
    }

    Bank(double balance, String accountHolderName)
    {
        this.balance = balance;
        this.accountHolderName = accountHolderName;
        System.out.println("Welcome to the Bank XYZ...");
    }

    void deposit(double amount)
    {
        balance += amount;
        System.out.println("Amount deposited successfully...");
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(double amount)
    {
        if(amount <= 0)
        {
            System.out.println("Invalid amount...");
        }
        else if(amount < balance + 500)
        {
            balance -= amount;
            System.out.println("Amount withdrawn successfully...");
            System.out.println("Current Balance: " + balance);
        }
        else
        {
            System.out.println("Minimum balance of 500 should be maintained...");
        }
    }

    void displayBalance()
    {
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
    }

}

class BankManagementSystem
{
    public static void main(String[] args)
    {
        Bank customer1 = new Bank();
        int n = 0;
        Scanner scanner = new Scanner(System.in);

        while (n != 4)
        {
            System.out.println("Menu\n-------------------\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit");

            n = scanner.nextInt();
            switch (n)
            {
                case 1:
                    System.out.println("Enter the amount to be deposited: ");
                    double amountToDeposit = scanner.nextDouble();
                    customer1.deposit(amountToDeposit);
                    break;

                case 2:
                    System.out.println("Enter the amount to be withdrawn: ");
                    double amountToWithdraw = scanner.nextDouble();
                    customer1.withdraw(amountToWithdraw);   
                    break;

                case 3:
                    customer1.displayBalance();
                    break;

                case 4:
                    System.out.println("Thank you for banking with us...");
                    break;
                    
                default:
                    System.out.println("Invalid choice...");

            }
        }
        
        


    }
}