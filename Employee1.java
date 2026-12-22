import java.util.Scanner;
public class Employee1 {
     int Emp_ID;
     String Name;
     double Salary;
    void displayEmployee1(){
        System.out.println("Employee ID: " +Emp_ID);
        System.out.println("Employee NAME: " +Name);
        System.out.println("Employee SALARY: " +Salary);
    }
    static class Manager extends Employee1{

    }
    static void main() {
        
    }
    static class Developer extends Employee1{

    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Manager m = new Manager();
        m.Emp_ID = sc.nextInt();
        m.Name = sc.nextLine();
        m.Salary = sc.nextDouble();
       
        Developer d = new Developer();
        d.Emp_ID = sc.nextInt();
        d.Name = sc.nextLine();
        d.Salary = sc.nextDouble();
        
        System.out.println("MANAGER DETAILS");
        m.displayEmployee1();
        System.out.println("DEVELOPER DETAILS");
        d.displayEmployee1();
        sc.close();
    }
}


