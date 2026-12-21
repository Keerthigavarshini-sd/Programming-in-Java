class stdt {
    String name = "ABCD";
    void display(){
        System.out.println(name);
    }
    void show(stdt s){
        s.display();
    }
    void calldisplay(){
        show(this);
    }
    
}
public class Main {
    public static void main(String[] args) {
        stdt s1 = new stdt();
        s1.calldisplay();
    } 
}

