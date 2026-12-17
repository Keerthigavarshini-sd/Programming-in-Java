public class student {
    String name;
    int rollno;
    double mark;

    void displaydetails(){
        System.out.println("Student name :" +name);
        System.out.println("Student rollno :" +rollno);
        System.out.println("Student mark :" +mark);
    }
    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "ABC";
        s1.rollno = 123;
        s1.mark = 87.5;

        s1.displaydetails();
            
    }
}

