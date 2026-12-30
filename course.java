import java.util.*;
class course {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet<>();
        course.add("C");
        course.add("JAVA");
        course.add("PYTHON");
        course.add("HTML");
        course.add("JAVA");
        course.add("C++");
        course.add("HTML");
        
        System.out.println(course);
        System.out.println(course.contains("C"));
        course.remove("PYTHON");
        System.out.println(course);
        System.out.println(course.size());

    }
}