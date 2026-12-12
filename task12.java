import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do{ 
            System.out.println("--MENU--");
            System.out.println("1,CHETTINADU");
            System.out.println("2.CHINESE");
            System.out.println("3.ITALIAN");
            System.out.println("4.MULTI-CUISINE");

            choice = sc.nextInt();
        } while (choice !=0 );
        System.out.println("WELCOME AGAIN");
        sc.close();
    }   
}
