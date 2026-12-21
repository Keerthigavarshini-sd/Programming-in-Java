public class BankAccount {
    private double balance;
    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Amount deposited: " +amount);
        }else{
            System.out.println("Insufficient deposit amount");
        }
    }
    public void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdrawn:" +amount);
        }else{
            System.out.println("Insufficient balance");

        }
    }
    public void displaybalance() {
        System.out.println("Current balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(5000);
        account.withdraw(2000);
        account.displaybalance();
    }
}




        
       
