import java.util.Scanner;
public class ifstatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if(mark>=80){
            System.out.println("GRADE : A");
        }
        sc.close();
    }
}
