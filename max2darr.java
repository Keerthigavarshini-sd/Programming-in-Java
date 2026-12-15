import java.util.Scanner;
public class max2darr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns:");
        int columns = sc.nextInt();

        int[][] arr = new int[rows][columns];

        System.out.println("Enter the elements of the array:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        sc.close();
        System.out.println("The maximum element in the array is: " + max);
   }

    
}
