import java.util.*;
class hashset {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(40);
        numbers.add(30);
        System.out.println(numbers);
        System.out.println(numbers.size());
    }
}