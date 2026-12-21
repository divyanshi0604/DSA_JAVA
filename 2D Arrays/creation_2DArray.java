import java.util.*;
public class creation_2DArray{
    //function to search a key in matrix
    public static boolean search(int matrix[][], int target ){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix.length; j++){
                if(matrix[i][j]==target){
                    System.out.println("(" + i + "," + j + ")");
                    return true;
                }
            }
        }return false;
    }//function to create a matrix
    public static void main(String args[]){
        int[][] matrix= new int[3][4];
        int n=3;
        int m=4;
        Scanner sc=new Scanner(System.in);
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        //loop to print the matrix
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j]+ " ");
            }System.out.println();
        }System.out.println();

        //calling the search function
        search(matrix, 5);
    }
}
