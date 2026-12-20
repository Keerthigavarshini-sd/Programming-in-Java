import java.util.Scanner;
public class EmployeeDetails {

    int id;
    String name;
    double salary;
    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();
        sc.nextLine(); // Consume leftover newline

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Current Salary: ");
        salary = sc.nextDouble();
    }

    void applyIncrement(double percentage) {
        salary = salary + (salary * percentage / 100);
    }
    void displayDetails() {
        System.out.println("--- Employee Details ---");
        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Salary : " + salary);
    }

    public static void main(String[] args) {
        EmployeeDetails emp = new EmployeeDetails();

        emp.getDetails();
        emp.applyIncrement(10);  
        emp.displayDetails();
    }
}
    

