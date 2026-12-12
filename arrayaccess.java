public class arrayaccess {
    public static void main(String[] args){
        int[] a ={ 10, 20, 30, 40};
        System.out.println("Method 1 : ");
        for ( int i = 0; i<a.length;i++){
            System.out.println(a[i]);
        }
        int[] b = new int[3];
        b[0] = 30;
        b[1] = 40;
        b[2] = 50;

        System.out.println("Method 2 : ");
        for(int i =0; i <b.length; i++){
            System.out.println(b[i]);
            
        }
    }
    
}
