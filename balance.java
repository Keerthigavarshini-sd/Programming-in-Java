import java.util.Scanner;
public class balance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter balanceamt :");
        double balanceamt = sc.nextDouble();
        System.out.println("Enter withdrawal amount");
        double amt = sc.nextDouble();
        try {
            if(amt > balanceamt || amt<=0){
               throw new IllegalArgumentException("INSUFFICIENT BALANCE");
            }else{
                balanceamt = balanceamt - amt;
                System.out.println("Remaining balance: " +balanceamt);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
