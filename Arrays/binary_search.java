import java.util.*;
public class binary_search{
    public static int bs(int Numbers[], int Key){
        int start=0;
        int end=Numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(Numbers[mid]==Key){
                return mid;
            }
            if(Numbers[mid]<Key){
                start=mid+1;
            }
            if(Numbers[mid]>Key){
                end=mid-1;
            }
        }return -1;
    } 

    public static void main(String args[]){
        int Numbers[]={2,5,6,10,15,17,19,23,24,50};
        int Key=10;
        System.out.println(bs(Numbers,Key));
    }
}