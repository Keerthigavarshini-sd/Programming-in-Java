import java.util.Scanner;
public class favourite {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your favourite colour:");
        String colour = sc.nextLine();

        System.out.print("Enter your favourite car:");
        String car = sc.nextLine();

        System.out.print("Enter your favourite bike:");
        String bike = sc.nextLine();

        sc.close();
    }    
}
