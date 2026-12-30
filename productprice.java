import java.util.*;
public class productprice {
    public static void main(String[] args) {
        TreeSet<Double> price = new TreeSet<>();
        price.add(29.00);
        price.add(52.00);
        price.add(99.00);
        price.add(39.00);
        price.add(120.00);
        price.add(159.00);
        System.out.println("ASCENDING ORDER : " +price);
        System.out.println("DESCENDING ORDER :" +price.descendingSet());
        System.out.println("LOWEST PRICE :" +price.first());
        System.out.println("HIGHEST PRICE :" +price.last());
        System.out.println(price.higher(99.00));
        System.out.println(price.lower(50.00));
        System.out.println(price.ceiling(120.00));
        System.out.println(price.floor(39.00));
      

    }
}
