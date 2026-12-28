import java.util.Scanner;

public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter password :");
        String password = sc.nextLine();
        try {
            if(password.length()< 8){
               throw new IllegalArgumentException("Password must comntain atleast 8 Character");
            }else{
                System.out.println("Password accepted");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
