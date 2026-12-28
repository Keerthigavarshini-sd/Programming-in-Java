import java.util.Scanner;
public class employeeexception {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER SALARY:" );
        double salary = sc.nextDouble();
       int bonus = sc.nextInt();
         System.out.println("ENTER BONUS:" );
        try {
            System.out.println("EMPLOYEE SALARY DETAILS");
            try {
                System.out.println("Salary: " +salary);
            } catch (Exception e) {
                System.out.println("Invalid type");
            }
            System.out.println("details checked");
            salary = salary * bonus; 
            System.out.println(salary);
        } catch (Exception e) {
            System.out.println("invalid employee");
        }
        System.out.println("application over");
        sc.close();
    }
}