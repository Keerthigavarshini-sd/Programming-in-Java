import java.util.*;
public class items {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("Rice");
        items.add("Wheat");
        items.add("Barley");
        items.add("Maize");
        items.add("Maida");
        items.add("Rava");

        System.out.println("Items purchased:" + items);
        items.set(1,"Sugar");
        System.out.println("Updated second item:" +items.get(1));
        System.out.println(items.contains("Maida"));
        items.remove(4);
        System.out.println("Items purchased finally: " + items);

    }
    
}
