import java.util.*;
public class MovieLinked {
    public static void main(String[] args) {
        LinkedList<String> movie = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        movie.add(sc.nextLine());
        movie.add(sc.nextLine());
        movie.add(sc.nextLine());
        movie.add(sc.nextLine());
        movie.add(sc.nextLine());

        System.out.println("Movies name:" +movie);
        movie.addFirst("Irandu Vaanam");
        System.out.println("Movies name:" +movie);
        movie.addLast("ANJAAN");
        System.out.println("Movies name:" +movie);
        System.out.println(movie.peekLast());
        System.out.println(movie.poll());
        movie.remove("SCENE");
        System.out.println("Movies name:" +movie);
    





        







        
    }
    
}
