import java.util.*;
class hashmap {
    public static void main(String[] args) {
        Map<Integer , String> students = new HashMap<>();
        students.put(101,"Nila");
        students.put(102,"Isaiyaazh");
        students.put(103,"Dhruv");
        students.put(104,"Mazhilan");
        
        System.out.println("Display all student records");
        for(Map.Entry<Integer,String> entry : students.entrySet()){
        System.out.println(entry.getKey() + " = " + entry.getValue());
       }
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        students.put(104,"EEE");
        System.out.println(students.get(104));
        
    }
}    

