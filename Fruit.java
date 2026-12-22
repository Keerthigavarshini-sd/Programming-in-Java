class Fruit {
    String name = "Apple";
}
class Juice extends Fruit{
    String name = "Fizz";
    void display(){
        System.out.println(name);
        System.out.println(super.name);

    }

public static void main(String[] args){
    Juice j = new Juice();
    j.display();
}
}


















