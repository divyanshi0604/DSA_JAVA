import java.util.*;
public class largest_number{
    public static int LN(int Numbers[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0; i<Numbers.length; i++){
            if(largest<Numbers[i]){
                largest=Numbers[i];
            }
            if(smallest>Numbers[i]){
                smallest=Numbers[i];
            }
        }
        System.out.println("smallest number is "+smallest);
        return largest;
        
    }
    public static void main(String args[]){
        int Numbers[]={2,6,20,5,8};
        System.out.println("largest number is "+LN(Numbers));
        
    }
}