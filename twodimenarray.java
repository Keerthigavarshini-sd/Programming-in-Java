import java.util.Scanner;
public class twodimenarray {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns:");
        int columns = sc.nextInt();

        int[][] array = new int[rows][columns];
        System.out.println("Enter elements of the array:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                array[i][j] = sc.nextInt();
            }
        }
        System.out.println("The 2D array is:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}

    

