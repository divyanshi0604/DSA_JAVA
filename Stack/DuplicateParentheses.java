import java.util.*;
public class DuplicateParentheses{
    public static boolean duplicate_Parentheses(String str){
        Stack<Character> s=new Stack<>();
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);

            //closing
            if(ch==')'){
                int count=0;
                while(s.peek()!='('){
                    s.pop(); //jab tak opening or closing ka pair na mile tab tak pop krte raho
                    count++;
                }
                if (count<1){
                    return true; //duplicate exists
                    
                }
                else{
                    s.pop(); //opening pair
                }

            }
            else{
                s.push(ch); //opening
            }
        } return false;
    }
    public static void main(String args[]){
        String str="(((a+b) + (c+d)))";
        System.out.println(duplicate_Parentheses(str));
    }
}