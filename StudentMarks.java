import java.util.Scanner;
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class StudentMarks {
    static void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Error: Invalid");
        }
        if(marks < 35){
            System.out.println("RESULT : FAIL");
        }
        else{
            System.out.println("RESULT : PASS");
        }
        
        System.out.println("Marks Scored: " + marks);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        try {
            validateMarks(marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        } 
            sc.close();
    }
}