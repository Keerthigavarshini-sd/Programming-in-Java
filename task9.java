import java.util.Scanner;
public class task9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the purchase amount:");
    double amt = sc.nextDouble();

    System.out.print("Enter the membership type:");
    String type = sc.nextLine();

    if(amt>= 5000){
        System.out.println("Eligible for membership");
        if(type==premium){
        amt =  amt*20/100;
        System.out.println("Final amount is" + amt);
        }else{
        amt =  amt*10/100;
        System.out.println("Final amount is" +  amt);

    }
    if(amt < 5000 && amt>=2000){
        amt = amt*5/100;
        System.out.println("Final amount is" +  amt);
    }
    sc.close();

    }
    
  }  
}