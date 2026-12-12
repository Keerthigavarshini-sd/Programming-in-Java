import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();

        if(num>0){
            System.out.println("Positive number");
        }else{
            System.out.println("Negative number");
        }
        sc.close();
    }
    
}
