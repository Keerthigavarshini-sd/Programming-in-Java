public class methodoverloading {
    static int div(int a , int b){
        return a / b;
    }
    static int div(int a , int b){
        return a / b;
    }
    static double div(double a ,double b,double c){
        return a / b / c;
    }
    public static void main(String[] args) {
        System.out.println(div(20,4));
        System.out.println(div(24,6));
        System.out.println(div(81,9,2));
     
    }
    
    
}
