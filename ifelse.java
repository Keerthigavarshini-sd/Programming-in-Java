import java.util.Scanner;
public class ifelse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if(mark>=35){
            System.out.println("Your are pass");
        }else{
            System.out.println("Reappear");
        }
        sc.close();
    }
}