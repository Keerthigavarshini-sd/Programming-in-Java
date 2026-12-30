import java.util.*;
public class collectionsort {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(96);
        marks.add(85);
        marks.add(74);
        marks.add(63);
        marks.add(52);

        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);

        
    }
}
