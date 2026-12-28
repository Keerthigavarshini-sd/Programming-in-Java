import java.util.Scanner;
public class Divide {
    static void  divide(int a,int b) throws Exception{
        if(b == 0){
            throw new Exception("Cannot divide by zero");
        }
        else{
            System.out.println(a/b);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a:");
        int a = sc.nextInt();
        System.out.print("Enter b:");
        int b = sc.nextInt();
        try {
            divide( a, b);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
