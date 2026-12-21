import java.util.*;
public class push_at_bottom{
    public static void bottom_push(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return; //push 4 at pbottom in empty stack
        }
        int top=s.pop();   //pop and store in top
        bottom_push(s, data);  //call next iteration
        s.push(top);   //after returning push all the elements stored in top
    }
    public static void main(String args[]){
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        bottom_push(s, 4);

        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}