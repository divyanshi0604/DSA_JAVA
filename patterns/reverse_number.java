import java.util.*;
public class reverse_number{
    public static void main(String args[]){
            int n= 678990;
            while(n>0){
                // printing the first remainder when divided by 10
                int s=n%10; 
                System.out.print(s);
                // eliminating the last digit that has been printed by dividing by 10
                n=n/10;
            }
    }}