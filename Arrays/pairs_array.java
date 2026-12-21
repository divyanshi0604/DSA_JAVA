import java.util.*;
public class pairs_array{
    public static int PA(int Numbers[]){
        int count=0; //count number of pairs
        for(int i=0; i<Numbers.length; i++){
            int current=Numbers[i];
            for(int j=i+1; j<Numbers.length; j++){
                System.out.print("(" + current + "," + Numbers[j] + ")");
                count++;
            }System.out.println();
        }
        System.out.println(count);
        return 0;
    }

    public static void main(String args[]){
        int Numbers[]={2,4,6,8,10};
        PA(Numbers);
    }
}