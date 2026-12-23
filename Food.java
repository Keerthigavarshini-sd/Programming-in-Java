abstract class Food {
    //INSTANCE VARIABLE
    String foodName;
    //CONSTRUCTOR
    Food(String foodName){
        this.foodName = foodName;
    }
    //ABSTRACT METHOD 
    abstract void prepareFood();

//CHILD CLASS
static class Pizza extends Food{
    //CONSTUCTOR
    Pizza(){
        super("Pizza");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing: " + foodName);
        System.out.println("Adding cheese");
        System.out.println(foodName + " ready!!");
    }
}
static class Burger extends Food{
    //CONSTRUCTOR
    Burger(){
        super("Burger");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing: " + foodName);
        System.out.println("Adding Veggies");
        System.out.println(foodName + "ready!!");
    }
   
}

public static void main(String[] args){
    Food f1 = new Pizza();
    Food f2 = new Burger();
    f1.prepareFood();
    System.out.println();
    f2.prepareFood();
}
}