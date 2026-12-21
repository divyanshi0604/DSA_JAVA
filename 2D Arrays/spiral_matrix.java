import java.util.*;
public class spiral_matrix{
    public static int SM(int matrix[][]){
    int StartRow=0;
    int StartCol=0;
    int EndRow=matrix.length-1;
    int EndCol=matrix[0].length-1 ;

    while(StartRow<=EndRow && StartCol<=EndCol){
        //top cols //j stands for col
        for(int j=StartCol; j<=EndCol ; j++){
            System.out.print(matrix[StartRow][j]+ " ");
        } 
        

        //right rows, i
        for(int i=StartRow+1; i<=EndRow; i++){
            System.out.print(matrix[i][EndCol]+ " ");
        }
        

        //bottom cols
        for(int j=EndCol-1; j>=StartCol; j--){
            if(StartCol==EndCol){
                break;
            }
            System.out.print(matrix[EndRow][j]+ " ");
            
        }
        

        //left rows
        for(int i=EndRow-1; i>=StartRow+1; i--){
            if(StartRow==EndRow){
                break;
            }
            System.out.print(matrix[i][StartCol]+ " ");
            
        }
        

        StartRow++;
        EndRow--;
        StartCol++;
        EndCol--;
    } return 0;
}

public static void main(String args[]){
    int matrix[][]={{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,16}};
    SM(matrix);
}
}