public class nestedtrycatch {
    public static void main(String[] args) {
        int totalamt = 5000;
        int quantity = 0;
        try {
            System.out.println("Order process started");
            try {
                int pricePerItem = totalamt / quantity;
                System.out.println("Price per item " +pricePerItem);
            } catch (ArithmeticException e) {
                System.out.println("Error : quantity cannot be zero");
            }
            System.out.println("order details checked");
            int [] orderid ={10, 11, 12, 13};
            System.out.println("orderid " +orderid[6]);
        } catch (Exception e) {
            System.out.println("error : unable to process");
        }
        System.out.println("application over");
    }
    
}