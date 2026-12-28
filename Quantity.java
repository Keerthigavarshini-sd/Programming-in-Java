import java.util.Scanner;
public class Quantity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print
        ("Enter quantity :");
        int qty = sc.nextInt();
        int price  = 100;
        try {
            if(qty <= 0){
               throw new IllegalArgumentException("Quantity must be greater than zero");
            }else{
                int totalPrice = qty * price;
                System.out.println("Total price = " + totalPrice);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}