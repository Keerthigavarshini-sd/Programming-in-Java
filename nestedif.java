import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if(mark >= 35){
            System.out.println("Your are pass");

            if(mark >= 80){
                 System.out.println("Passed with distinction");
            }else{
                System.out.println("Better luck next time");
            }
        }else{
            System.out.println("Reappear");
        }
    
        sc.close();
    }
}
