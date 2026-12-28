public class ExceptionHandling {

    public static void main(String[] args) {
        int a = 15;
        int b = 0;
        try{
            int result = a / b;
            System.out.println(result);
        }
        catch(ArithmeticException e ){
            System.out.println("Cannot divide");
        }
        System.out.println("Program completed");
    }
}