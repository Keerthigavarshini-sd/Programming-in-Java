import java.util.Scanner;
public class mattrans {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns:");
        int columns = sc.nextInt();
        int[][] matrix = new int[rows][columns];
        System.out.println("Enter matrix:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("The transpose of the matrix is:");
        for(int i=0; i<columns; i++){
            for(int j=0; j<rows; j++){
                System.out.print(matrix[j][i] + " ");
                
            }
            System.out.println();
        }
        sc.close();
    }
}

