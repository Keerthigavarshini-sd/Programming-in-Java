
public class multidimenarray {
    public static void main(String[] args){
        int[][][][] arr ={
            {
                {1,2,3},
                {4,5,6}
            },
            {
                {7,8,9},
                {10,11,12}
            },
            {
                {13,14,15},
                {16,17,18}
            }
        };
        for(int i =0; i<3; i++){
            for(int j = 0; j<3; j++){
                for(int k = 0; k <3; k++){
                    for(int l = 0; l <3; l++){
                    System.out.print(arr[i][j][k][l] + " ");
                }
                System.out.println();
            }
            System.out.println("Next block");
            }
    
        } 
    }   
}