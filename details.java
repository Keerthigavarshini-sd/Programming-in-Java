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
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
} 
public class details{
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101,"abc",78));
        students.add(new Student(102,"def",83));
        students.add(new Student(103,"ghi",64));
        students.add(new Student(104,"jkl",58));
        students.add(new Student(105,"mno",91));

        Collections.sort(students);
        System.out.println("Students sorted by marks: ");
        for (Student s  : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
            
        }

    }
}
