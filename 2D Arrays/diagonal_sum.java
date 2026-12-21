import java.util.*;
public class diagonal_sum{
    public static int DS(int matrix[][]){
        int sum=0;
        //Approach 1: Brute force method: TC O(n)^2

        // for(int i=0; i<matrix.length; i++){
        //     for(int j=0; j<matrix[0].length; j++){
        //         if(i==j){
        //             sum+=matrix[i][j];
        //         }
        //         else if(i+j==matrix.length-1){
        //             sum+=matrix[i][j];
        //         }
        //     }
        // }return sum;

        //approach 2: O(n)
        for(int i=0; i<matrix.length; i++){
            //primary diagonal
            sum+=matrix[i][i];

            //secondary diagonal
            if(i!=(matrix.length-1-i)){
            // i+j=matrix.length-1 this implies j=matrix.length-1-i
            sum+=matrix[i][matrix.length-1-i];
            }
        }return sum;
    }

    public static void main(String args[]){
        int matrix[][]={{1,2,3},
                        {5,6,7},
                        {8,9,10}};
        System.out.println(DS(matrix));
    }
}