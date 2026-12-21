import java.util.*;
public class max_subarray_bykadane{
    public static int msk(int Numbers[]){
        int current_sum=0;
        int max_subarray=Integer.MIN_VALUE;
        for(int i=0; i<Numbers.length; i++){
            //if currsum is negative make it 0
            current_sum=current_sum + Numbers[i];
            if(current_sum<0){
                current_sum=0;
            }//update maxsubarray by taking maximum out of current sum and max subarray
            max_subarray=Math.max(current_sum,max_subarray);
            
        }System.out.print(max_subarray);
        return 0; 
    }
    
    //if the array is negative then the current sum will be smallest negative integer, in this case it is -1
    public static int neg_array(int Num[]){
        int cs=0;
        int ms=Integer.MIN_VALUE;
        for(int i=0; i<Num.length; i++){
            //take max of number at i index and current sum and assign it to current sum 
            cs=Math.max(Num[i],cs+Num[i]);
            ms=Math.max(cs,ms);
        }System.out.println(ms);
        return 0;
    }
    
    public static void main(String args[]){
        int Numbers[]={-2,-3,4,-1,-2,1,5,-3};
        msk(Numbers);

        System.out.println();

        int Num[]={-1,-2,-3,-4};
        neg_array(Num);

    }
}