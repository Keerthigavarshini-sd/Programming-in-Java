import java.util.Scanner;

public class Smartcalc {

    // Addition method
    static double add(double a, double b) {
        return a + b;
    }

    // Subtraction method
    static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication method
    static double multiply(double a, double b) {
        return a * b;
    }

    // Division method
    static double divide(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== SMART CALCULATOR =====");

            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter first number: ");
                double a = sc.nextDouble();

                System.out.print("Enter second number: ");
                double b = sc.nextDouble();

                double result = 0;

                switch (choice) {

                    case 1:
                        result = add(a, b);
                        break;

                    case 2:
                        result = subtract(a, b);
                        break;

                    case 3:
                        result = multiply(a, b);
                        break;

                    case 4:
                        if (b == 0) {
                            System.out.println("Cannot divide by zero!");
                            continue;
                        }
                        result = divide(a, b);
                        break;
                }

                System.out.println("Result = " + result);

            } 
            else if (choice == 5) {

                System.out.println("Thank you for using Smart Calculator!");

            } 
            else {

                System.out.println("Invalid choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}