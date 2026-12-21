import java.util.*;
public class selection_sort{
    public static int SS(int arr[]){
        for(int i=0; i<=arr.length-2;i++){
            //initilising minimum position to i
            int min_position=i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[min_position]>arr[j]){
                    min_position=j;

                }
            }
            //swapping in outer lopp to prevent lots of swapping
            int temp=arr[min_position];
            arr[min_position]=arr[i];
            arr[i]=temp;

        } return 0;
    }

    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
        }System.out.println();
    }

    public static void main(String args[]){
        int arr[]={5,4,1,3,2};
        SS(arr);
        printarr(arr);
    }
}