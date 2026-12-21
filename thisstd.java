public class thisstd {
    String name;
    int age;

    thisstd(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }

public static void main(String[] args) {
    thisstd s1 = new thisstd("abc",18);
    s1.display();
}
}
