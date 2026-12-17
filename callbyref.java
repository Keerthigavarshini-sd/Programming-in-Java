public class callbyref {
    String name;
    static void  changeName(callbyref s){
        s.name = "xyz";
    }
    public static void main(String[] args){
        callbyref c1 = new callbyref();
        c1.name = "Abc";
        System.out.println("before:" +c1.name);
        changeName(c1);
        System.out.println("after:" +c1.name);
    }
}


