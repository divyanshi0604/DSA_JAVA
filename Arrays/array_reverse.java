import java.util.*;
public class array_reverse{
    public static int AR(int Numbers[]){
        int start=0;
        int end=Numbers.length-1;
        while(start<end){
            int temp=Numbers[end];
            Numbers[end]=Numbers[start];
            Numbers[start]=temp;

            start++;
            end--;

        }return 0;
    }

    public static void main(String args[]){
        int Numbers[]={2,4,10,6,8,1};
        AR(Numbers);
        for(int i=0; i<Numbers.length; i++){
            System.out.print(Numbers[i]);
        }
    }
}