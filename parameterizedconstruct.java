public class parameterizedconstruct {
    String name;
    int age;
 
    parametrizedconstruct(String n, int a){
      name = n;
      age = a;
    }
    void display(){
    System.out.println(name);
    System.out.println(age);
    }

public static void main(String[]args){
    parameterizedconstruct s1 = new parameterizedconstruct("ABC",18);
    parameterizedconstruct s2 = new parameterizedconstruct("xyz",19);
    s1.display();
}
}
