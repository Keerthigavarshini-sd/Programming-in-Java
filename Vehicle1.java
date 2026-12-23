public class Vehicle1 {
    void start(){
        System.out.println("The vehicle starts");

    }
static class Bike extends Vehicle1{
    @Override
    void start(){
        System.out.println("The bike starts");
    }
} 
static class Car extends Vehicle1{
    @Override
    void start(){
        System.out.println("The car starts ");
    }
}
static class Bus extends Vehicle1{
    @Override
    void start(){
        System.out.println("The bus starts");
    }
}
public static void main(String[] args) {
    Vehicle1 b = new Bike();
    b.start();

    Vehicle1 c = new Car();
    c.start();

    Vehicle1 s = new Bus();
    s.start();
}
}