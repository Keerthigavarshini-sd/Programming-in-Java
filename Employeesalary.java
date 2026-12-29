import java.util.*;
public class Employeesalary {
    public static void main(String[] args) {
        ArrayList<Integer> salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no of employee's salary: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter salary: ");
            int salaries = sc.nextInt();
            salary.add(salaries);
            System.out.println("Salaries:" +salaries);
        }
        System.out.println("Total employee:" +salary.size());
        System.out.println(salary.contains(25000));
    }
    
}
