import java.util.*;
class course {
    public static void main(String[] args) {
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        movie.add("IRANDU VAANAM");
        movie.add("AOT");
        movie.add("AMARAN");
        movie.add("OM");
        movie.add("ANJAAN");
        
        System.out.println(movie);
        System.out.println(movie.contains("OM"));
        movie.remove("ANJAAN");
        System.out.println(movie);
        System.out.println(movie.size());
    }
}


