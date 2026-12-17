public class oddeven {
    static void check(int x){
        if(x % 2 ==0){
            System.out.println(+x+ " is even");
        }
        else {
            System.out.println(+x+ " is odd");
        }
    }
    public static void main(String[] args) {
        check(20);
        check(17);
        check(16);

       
    }
    
}
