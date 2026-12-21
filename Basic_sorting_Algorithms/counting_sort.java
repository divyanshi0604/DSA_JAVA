import java.util.*;
public class counting_sort{
    public static int Cs(int arr[]){
        int max_arr=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            max_arr=Math.max(max_arr, arr[i]);
        }

        int[] count=new int[max_arr+1];
        for(int i=0; i<arr.length; i++){
            //jo element h array ka at i vo count array k index ki tarah act kar raha hai
            count[arr[i]]++;
        }

        int j=0;
        for(int i=0; i<count.length; i++){
            while(count[i]>0){
            arr[j]=i;
            j++;
            count[i]--;
        }
        }
        return 0;
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
        }
    }
    public static void main(String args[]){
        int arr[]={4,2,2,8,3,3,1};
        Cs(arr);
        printarr(arr);
    }
}