import java.util.*;
public class insertion_sort{
    public static int IS(int arr[]){
        for(int i=1; i<arr.length; i++){
            int key=i;
            int j=i-1;
            //finding out the correct position, and shifting greater element to right
            while(j>=0 && arr[j]>arr[key]){
                arr[j+1]=arr[j];
                j--;
            }
            //inserting element to the correct position
            arr[j+1]=key;
        } return 0;
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);

        }System.out.println();
    }
    public static void main(String args[]){
        int arr[]={5,4,1,3,2};
        IS(arr);
        printarr(arr);
    }
}