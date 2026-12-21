public class stdconstructor {
    String name;
    int age;

    stdconstructor(){
        name = "abc";
        age = 19;
    }

    void display(){
        System.out.println(name);
        System.out.println(age);
    }

public static void main(String[] args){
    stdconstructor s1 = new stdconstructor();
    s1.display();
    
}
}

    

