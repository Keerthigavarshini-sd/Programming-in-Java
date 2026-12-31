public class Doubleparametergeneric {
    public static<T, U> void display(T name, U mark){
        System.out.println("Student : " +name+
        " - " +mark);
    }
    public static void main(String[] args){
        display("abc",77);
        display("def",83);
        display("pqr",87.5);
        display("xyz",64);
    }
}

    
