import java.util.Scanner;
public class multidimenarr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of sections:");
        int sections = sc.nextInt();

        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns:");
        int columns = sc.nextInt();

        int[][][] array = new int[sections][rows][columns];
        System.out.println("Enter elements of the 3D array:");
        for(int i = 0; i<sections; i++){
            for(int j=0; j<rows; j++){
                for(int k=0; k<columns; k++){
                    array[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println("The 3D array is:");
        for(int i = 0; i<sections; i++){
            System.out.println("Next block:");
            for(int j=0; j<rows; j++){
                for(int k=0; k<columns; k++){
                    System.out.print(array[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
    
}
