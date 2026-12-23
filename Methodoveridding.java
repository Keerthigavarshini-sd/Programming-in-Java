public class Methodoveridding {
    void sound(){
        System.out.println("Animal makes a sound");
    }
static class Dog extends Methodoveridding{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
static class Cat extends Methodoveridding{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public static void main(String[] args){
        Methodoveridding d = new Dog();  //Dynamic dispatch 
        d.sound();

        Methodoveridding c = new Cat();  //Dynamic dispatch 
        
        c.sound();
    }
}
