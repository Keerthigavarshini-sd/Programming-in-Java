import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(Employee e){
        return this.salary - e.salary;
    }
} 
public class emp{
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee (101,"abc", 25000));
        employees.add(new Employee(102,"def",83000));
        employees.add(new Employee(103,"ghi",64000));
        employees.add(new Employee(104,"jkl",58000));
        employees.add(new Employee(105,"mno",91000));

        Collections.sort(employees);
        System.out.println("Employees sorted by salary: ");
        for (Employee e : employees) {
            System.out.println(e.id + " " + e.name + " " + e.salary);
            
        }
    }
}
