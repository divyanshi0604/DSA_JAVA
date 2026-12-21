import java.util.*;
public class sum_subarray{
    public static int subarray(int Numbers[]){
        int minsum=Integer.MAX_VALUE;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0; i<Numbers.length; i++){
            for(int j=i; j<Numbers.length; j++){
                int sum=0;
                for(int k=i; k<=j; k++){
                    sum=sum+Numbers[k];
                    System.out.print(Numbers[k]+" ");
                }System.out.println();
                System.out.println("sum of subarray is "+sum);
                if(sum>maxsum){
                    maxsum=sum;
                    
                }
                if(sum<minsum){
                    minsum=sum;
                    
                }

            }System.out.println();
        }
        
        System.out.println("maxsum is"+maxsum);
        System.out.println("minsum is"+minsum);
        return 0;
    }
    public static void main(String args[]){
        int Numbers[]={2,4,6,8,10};
        subarray(Numbers);
    }
}
