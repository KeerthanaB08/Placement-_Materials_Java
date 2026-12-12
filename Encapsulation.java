import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private double balance;
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void deposit(double amount) {
        if(amount > 0) {
            this.balance += amount;
        }
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public double getBalance() {
        return balance;
    }
    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            this.balance -= amount;
        }
        else{
            System.out.println("Invalid withdrawal amount.");
        }
    }

}
public class Encapsulation {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();
        account.setAccountNumber("123456789");
        System.out.println("AccountNumber:" +account.getAccountNumber());
        System.out.println("Enter depoist amount:" );
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);
        System.out.println("Current Balance: " + account.getBalance());
        System.out.println("Enter withdrawal amount:" );
        double withdrawalAmount = sc.nextDouble();
        account.withdraw(withdrawalAmount);
        System.out.println("Current Balance:" + account.getBalance());
        sc.close();
    }
    
}
