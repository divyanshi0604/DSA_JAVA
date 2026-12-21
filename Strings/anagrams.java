import java.util.*;
public class anagrams{
    public static void main(String args[]){

    String str1="race";
    String str2="care";

    //check legnth of string
    if(str1.length()==str2.length()){
        //convert into lowercase
        str1=str1.toLowerCase();
        str2=str2.toLowerCase();

        //convert into character array from string so that it can compare elements of array
        char[] str1_arr=str1.toCharArray();
        char[] str2_arr=str2.toCharArray();


        //sort array in lphabetical order
        Arrays.sort(str1_arr);
        Arrays.sort(str2_arr);

        //compare 
        if( Arrays.equals(str1_arr,str2_arr)){
            System.out.println("both are anagrams");
        }
        else{
            System.out.println("not anagrams");
        }
    }
    else{
        System.out.println("not anagrams");
    }

    }
}