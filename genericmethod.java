public class genericmethod {
    public static<T> void display(T value){
        System.out.println("Value: " +value);
    }
    public static void main(String[] args){
        display(77);
        display("JAVA");
        display(87.5);
        display('A');
    }
}
