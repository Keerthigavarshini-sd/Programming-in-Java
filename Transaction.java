abstract class Transaction {
    String TransactionMode;
    //CONSTRUCTOR
    Transaction(String TransactionMode){
        this.TransactionMode = TransactionMode; 
    }
    //ABSTRACT METHOD 
    abstract void mode();

//CHILD CLASS
static class Upipayment extends Transaction{
    //CONSTUCTOR
    Upipayment(){
        super("Gpay");
    }
    @Override
    void mode(){
        System.out.println("Amount transferred successfully via " +TransactionMode);
    }
}
static class CreditCard extends Transaction{
    //CONSTRUCTOR
    CreditCard(){
        super("Card");
    }
    @Override
    void mode(){
        System.out.println("Amount transferred successfully via " +TransactionMode);
}
}
public static void main(String[] args){
    Transaction m1 = new Upipayment();
    Transaction m2 = new CreditCard();
    m1.mode();
    m2.mode();
}
}