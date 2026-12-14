import java.util.Scanner;

public class matrixsub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns:");
        int columns = sc.nextInt();

        int[][] P = new int[rows][columns];
        int[][] Q = new int[rows][columns];
        int[][] R = new int[rows][columns];

        System.out.println("Enter first matrix:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                P[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                Q[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                R[i][j] = P[i][j] - Q[i][j];
            }
        }
        System.out.println("The difference of the matrices is:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                System.out.print(R[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
