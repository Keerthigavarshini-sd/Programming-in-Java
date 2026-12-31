import java.util.*;
public class Linkedhashmap{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashMap<Integer, Double> emp = new LinkedHashMap<>();

        emp.put(101, 25000.0);
        emp.put(102, 30000.0);
        emp.put(103, 35000.0);

        System.out.println("Employee Details: " + emp);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.println("Salary: " + emp.get(id));

        System.out.print("Enter ID to check: ");
        int check = sc.nextInt();

        System.out.println("Present: " + emp.containsKey(check));

        System.out.print("Enter ID to update: ");
        int updateId = sc.nextInt();

        System.out.print("Enter new salary: ");
        double salary = sc.nextDouble();

        if (emp.containsKey(updateId)) {
            emp.replace(updateId, salary);
        } else {
            System.out.println("Employee not found");
        }
        System.out.print("Enter ID to remove: ");
        int remove = sc.nextInt();

        emp.remove(remove);

        System.out.println("Final Details: " + emp);

        sc.close();
    }
}