public class logical {
    public static void main(String[] args){
        int attendance = 60;
        boolean feepaid = true;
        System.out.println(attendance >= 90 && feepaid);
        
        boolean hasid = true;
        boolean haspass = true;
        System.out.println( hasid || haspass);
        
        boolean ispresent = false;
        System.out.println(!ispresent);
    }
    
}
