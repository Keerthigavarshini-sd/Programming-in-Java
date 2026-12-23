public class Methodoverloading {
    static int add(int a , int b){
        return a+b;
    }
    static int add(int a, int b, int c){
        return a+b+c;
    }    
    static double add(double a, double b){
        return a+b;
    }
    static double add(int a , double b){
        return a+b;
    }
    static double add(double b, int a){
        return a+b;
    }

    public static void main(String[] args){
        System.out.println(add(10,20));
        System.out.println(add(10,20,30));
        System.out.println(add(25.6,35.4));
        System.out.println(add(13,7.0));
        System.out.println(add(16.5,3));
    }
}
