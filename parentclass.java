public class parentclass {
    void display(){
        System.out.println("Parent class method ");
    }
}
class Child extends parentclass{
    void display(){
        System.out.println("Child class method ");
    }
    void show(){
        display();
        super.display();
    }

public static void main(String[] args){
    Child c = new Child();
    c.show();
}
}
