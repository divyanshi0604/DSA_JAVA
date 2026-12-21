import java.util.*;
public class bin_to_dec{
    public static void bintodec(int bin_num){
        int pow=0;
        int dec=0;
        int mynum=bin_num;
        while(bin_num>0){
            int last_dig=bin_num%10;
            dec=dec + (last_dig*(int)Math.pow(2,pow));
            pow++;
            bin_num=bin_num/10;
        }
        System.out.println(dec);
    }

    public static void main(String args[]){
        bintodec(101);
    }
}