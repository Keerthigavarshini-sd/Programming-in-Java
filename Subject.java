import java.util.*;
public class Subject {
    public static void main(String[] args) {
        ArrayList<String> sub = new ArrayList<>();
        sub.add("Tamil");
        sub.add("English");
        sub.add("Maths");
        sub.add("Science");
        sub.add("Social");

        ListIterator<String> itr = sub.listIterator();
        System.out.println("SUBJECTS IN FORWARD DIRECTION");
        while(itr.hasNext()){
            System.out.print(" " +itr.next());
        }

        System.out.println("\n SUBJECTS IN BACKWARD DIRECTION" );
        while(itr.hasPrevious()){
            System.out.print(" " +itr.previous());
        }
       
    }
    
}
