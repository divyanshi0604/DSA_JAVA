import java.util.*;
public class stock_span{
    public static void stockspan(int stock[], int span[]){
        Stack<Integer> s= new Stack<>();
        span[0]=1;
        s.push(0);

        for(int i=0; i<stock.length; i++){   //check daily span
            int currprice=stock[i];  //current day stock
            while(!s.isEmpty() && currprice>stock[s.peek()]){   //jab tak stack empty nahi hota aur current stock agar bada ho jata h last peeked stock se yaani current se pehke wale stock se
                s.pop();  //toh chote wale stock ko stack se pop krdo
            }
            if(s.isEmpty()){  //agar poora khali ho gya h
                span[i]=i+1;  //span ho jayga i +1
            }
            else{
                int prevHigh=s.peek();  //last high stock nikalo= jo ki top of stack hoga
                span[i]=i-prevHigh;  //span ho jayga current wale se prev wala minus
            }
            s.push(i);
        }
    }
    public static void main(String args[]){
        int stock[]={100, 80, 60, 70, 60, 85, 100};
        int span[]=new int[stock.length];

        stockspan(stock, span);
        for(int i=0; i<span.length; i++){
            System.out.println(span[i] + "");
        }
    }
}