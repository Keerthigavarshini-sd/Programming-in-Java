import java.util.*;
public class validmarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] marks = input.split(" ");

        List <Integer> validnum = new ArrayList<>();
        boolean hasInvalidInputs = false;

        for(String num : marks){
            try {
                validnum.add(Integer.parseInt(num));
            } catch (NumberFormatException e) {
                hasInvalidInputs = true;
            }
        }
        if(validnum.isEmpty()){
            System.out.println("No valid integer to calculate average");
        }else{
            double sum = 0;
            for(int total : validnum){
                sum += total;
                
            }
            double average = sum / validnum.size();
            System.out.println("Average: " +average);
        }
        sc.close();
    }
}
