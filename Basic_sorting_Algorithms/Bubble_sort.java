import java.util.*;
public class Bubble_sort{
    public static int BS(int nums[]){
        for(int turns=0; turns<=nums.length-2; turns++){
            for(int j=0; j<=nums.length-2-turns; j++){
                if(nums[j]>nums[j+1]){
                    //swapping elements to sort array
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;               
             }
            }
        } return -1;
    } //to print the array
    public static void printarr(int nums[]){
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i]);
        }System.out.println();
    }

    public static void main(String args[]){
        int nums[]={5,4,1,3,2};
        BS(nums);
        printarr(nums);
    }
    
}