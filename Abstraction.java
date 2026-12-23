abstract class Abstraction {
    abstract void sound();

static class Dog extends Abstraction{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
static class Cat extends Abstraction{
    @Override 
    void sound(){
        System.out.println("Cat Meows");
    }
}
public static void main(String[] args){
    Dog d = new Dog();
    Cat c = new Cat();
    d.sound();
    c.sound();
}
}