import java.util.*;

public class Treemap{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeMap<Integer, Double> emp = new TreeMap<>();

        emp.put(103, 35000.0);
        emp.put(101, 25000.0);
        emp.put(102, 30000.0);

        System.out.println("Employee Details: " + emp);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.println("Salary: " + emp.get(id));
        System.out.println("First Employee ID: " + emp.firstKey());
        System.out.println("Last Employee ID: " + emp.lastKey());

    
        System.out.print("Enter ID to remove: ");
        int remove = sc.nextInt();

        emp.remove(remove);

        System.out.println("Final Details: " + emp);

        sc.close();
    }
}