import java.util.Scanner;
public class elseif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();
        
        if (mark >= 90 && mark<=100){
            System.out.print("Grade A");
        }
        else if(mark >= 80){
             System.out.print("Grade B");
        }
        else if(mark >= 70){
             System.out.print("Grade C");
        }
        else if(mark >= 60){
             System.out.print("Grade D");
        }
        else if(mark <60){
             System.out.print("FAIL");
        }
        else{
             System.out.print("Invalid");
        }
        sc.close();
        

    }
    
}
