public class trycatch {
    public static void main(String[] args) {
        int [] arr = {5, 10, 15, 20};
        try {
            int result = 5 / 2;
            System.out.println(result);
            System.out.println(arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        System.out.println("Program completed");
    }
    
}
