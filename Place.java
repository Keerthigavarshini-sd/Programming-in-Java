public class Place {
    void place(){
  
        System.out.println("TAMILNADU");
        System.out.println("COIMBATORE");
        System.out.println("KALAPATTI");
    
    }
    class Address extends Place{
        void Add(){
            System.out.println("RESIDENTIAL ADDRESS");

        } 
    }
    class Details extends Address{
        void Detail(){
            System.out.println("LOCATION DETAILS");
        }
    }
    public static void main(String[] args) {
       Details d = new Details();
       d.place();
       d.Add();
       d.Detail();
}
}