public class staticinstance {
    String character;
    static void displayavengers(){
        System.out.println("Doomsday");
    }
    //INSTANCE METHOD 
    void displaycharacter(){
      System.out.println("Character name:" +character);
    }
    public class main{
        public static void main(String[]args){
            staticinstance.displayavengers();

        staticinstance c1 = new staticinstance();
        c1.character = "THOR";
        c1.displaycharacter();

        staticinstance c2 = new staticinstance();
        c2.character = "THANOS";
        c2.displaycharacter();
        }
    }
}
