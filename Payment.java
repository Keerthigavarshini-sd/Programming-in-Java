public class Payment {
    void pay(String mode, double amount){
        System.out.println("Paying :" +amount+ " via " +mode);
    }

static class Upipayment extends Payment{
    @Override 
    void pay(String mode, double amount){
        System.out.println("Zero-free UPI " + amount + mode);
    }
}
public static void main(String[] args){
    Payment p = new Upipayment();
    p.pay("Gpay",1200.30);
}
}