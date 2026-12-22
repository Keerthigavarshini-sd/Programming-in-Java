public class Bank {

    private double balance;

    // Setter method
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Insufficient deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void displayBalance() {
        System.out.println("Current balance: " + getBalance());
    }

    public static void main(String[] args) {

        Bank account = new Bank();

        account.setBalance(0);

        account.deposit(5000);
        account.withdraw(2000);
        account.displayBalance();
    }
}

    

