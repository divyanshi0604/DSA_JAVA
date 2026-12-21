import java.util.*;
public class max_subarray{
    public static int MS(int Numbers[]){
        int max_subarray=Integer.MIN_VALUE;
        int current_sum=0;

        int[] prefix=new int[Numbers.length];
        prefix[0] = Numbers[0];
        //calulate prefix array
        for(int i=1; i<Numbers.length; i++){
            prefix[i]= prefix[i-1] + Numbers[i];
        }
        //calculate subarray
        for(int i=0; i<Numbers.length; i++){
            int start=i;
            for(int j=i; j<Numbers.length; j++){
                int end=j;
                current_sum = start==0? prefix[end] : prefix[end]-prefix[start-1];
            }
        }
        if(max_subarray<current_sum){
            max_subarray=current_sum;
            System.out.println(max_subarray);
        }
        return 0;
    } 
    
    public static void main(String args[]){
        int Numbers[]={1,-2,6,-1,3};
        MS(Numbers);
    }
}
