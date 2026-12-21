import java.util.*;
public class print_subarrays{
    public static int PS(int Numbers[]){
        int count=0;
        for(int i=0; i<Numbers.length; i++){
            for(int j=i; j<=Numbers.length; j++){
                for(int k=i; k<j; k++){
                    System.out.print(Numbers[k]+" ");
                    
                }
                count++;
                System.out.println();
            }System.out.println();
        }System.out.println("total subarrays:" +count);
        return 0;
    }

    public static void main(String args[]){
        int Numbers[]={2,4,5,7,9,10,14};
        PS(Numbers);
    }
}