public class stringmethod {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Honesty is best");
         // Append 
        sb.append(" policy.");
        System.out.println(sb);
        //INSERT
        sb.insert(10 ," THE");
        System.out.println(sb);

        sb.delete(11,14);
        System.out.println(sb);

        sb.deleteCharAt(1);
        System.out.println(sb);

        sb.replace(0,6,"TRUST");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
        
        System.out.println(sb.length());

        sb.setCharAt(2,'J');
        System.out.println(sb);

        System.out.print(sb.capacity());

        

    }
}
