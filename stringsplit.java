public class stringsplit {
    public static void main(String[] args) {
        String str = "WONDERS OF THE WORLD";
        System.out.println(str);
        String[] arr = str.split("");
        
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        
    }
    
}
