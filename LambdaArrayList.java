import java.util.ArrayList;
public class LambdaArrayList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Nila");
        students.add("Shahara");
        students.add("Dhruv");
        students.add("Vikram");

        students.forEach(student -> System.out.println(student));
    }

}
