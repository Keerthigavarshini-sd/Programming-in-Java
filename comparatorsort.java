import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}
class NameComparator implements Comparator<Student>{
    public int compare(Student s1, Student s2){
        return s1.name.compareTo(s2.name);
    }
}

public class comparatorsort{
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101,"abc",78));
        students.add(new Student(102,"def",83));
        students.add(new Student(103,"ghi",64));
        students.add(new Student(104,"jkl",58));
        students.add(new Student(105,"mno",91));

        Collections.sort(students, new NameComparator());
        System.out.println("Students sorted by names: ");
        for (Student s  : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
            
        }
    }
}

