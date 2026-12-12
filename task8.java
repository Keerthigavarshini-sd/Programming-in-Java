import java.util.Scanner;
public class task8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    
        System.out.print("Enter your age:");
        int age = sc.nextInt();

        if (age >= 18){
            System.out.println("You are eligible vote");
            if(age >=60){
                System.out.println("Eligible for citizenship");
            }else{
                System.out.println("Not eligible for citizenship");
            }
        }else{
            System.out.println("You are eligible to vote");
        }
        sc.close();
    }
    
}
