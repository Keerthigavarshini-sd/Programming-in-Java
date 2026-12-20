import java.util.Scanner;
public class BankDetails {
    static Scanner sc = new Scanner(System.in);
    static String accountHolder;
    static int accountNumber;
    static double balance;

    static void getDetails() {
        System.out.print("Enter Account Holder Name: ");
        accountHolder = sc.nextLine();
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextInt();
        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();
    }

    static void deposit() {
        System.out.println("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        balance = balance + amount;
        System.out.println("New Balance: " + balance);
    }

    static void withdraw() {
        System.out.println("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    static void showDetails() {
        System.out.println("\n--- Final Account Details ---");
        System.out.println("Name    : " + accountHolder);
        System.out.println("Acc No  : " + accountNumber);
        System.out.println("Balance : " + balance);
    }

    public static void main(String[] args) {
        getDetails();
        deposit();
        withdraw();
        showDetails();
    }
}
