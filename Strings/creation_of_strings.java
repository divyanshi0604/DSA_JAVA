import java.util.*;
public class creation_of_strings{
    public static void main(String args[]){
        String str="abcd";
        String str1= new String("xyz");

        //for taking input
        Scanner sc=new Scanner(System.in);
        //for taking input as just single word
        String name=sc.next();
        System.out.println(name);
        //for taking input for whole line
        sc.nextLine();
        String fullName=sc.nextLine();
        System.out.println(fullName);
        
        //concatination
        String concat=name+ " " + fullName;
        System.out.println(concat);

        //to find length of the string
        System.out.println(name.length());

        //to find some specfic character in a string
        System.out.println(name.charAt(0));

    }
}