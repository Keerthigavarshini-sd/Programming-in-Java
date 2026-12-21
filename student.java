public class student {
    String name;
    int age;
    String department;

    student(){
        name = "unknown";
        age = 0;
        department = "nil";
    }

    student(String n){
        name = "n";
        age = 10;
        department = "EEE";
    }

    student(String n, int a){
        name = n;
        age = a;
        department = "ECE";
    }

    student(String n,int a, String d){
        name = n;
        age = a;
        department = d;
    }

    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }

    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student("abcd");
        student s3 = new student("efg",12);
        student s4 = new student ("pqr",15,"CSE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
