import java.util.Scanner;
public class task7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1:");
        int num1 = sc.nextInt();

        System.out.print("Enter number 2:");
        int num2 = sc.nextInt();

        System.out.print("Enter number 3:");
        int num3 = sc.nextInt();

        if(num1>num2 && num1>num3){
            System.out.println("The largest number" + num1);
            
        }
        if(num2>num1 && num2>num3){
            System.out.println("The largest number" + num2);
            
        }else{
            System.out.println("The largest number" + num3);

        }
        sc.close();
    }
    
}
