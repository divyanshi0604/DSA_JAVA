import java.util.*;
public class queue_stack_usingDeque{
    //stack implementation using deque
    static class Stack{
        Deque<Integer> deque=new LinkedList<>();
        public void push(int data){
            deque.addLast(data);
        }

        public int pop(){
            return deque.removeLast();
        }

        public int peek(){
           return deque.getLast();
        }
    }

    //queue implementation using deque
    static class Queue{
        Deque<Integer> deque=new LinkedList<>();
        public void add(int data){
            deque.addLast(data);
        }
        public int remove(){
            return deque.removeFirst();
        }
        public int peek(){
            return deque.getFirst();
        }
    }
    public static void main(String args[]){
        Stack s=new Stack();
        
        s.push(1);
        s.push(2);
        s.push(3);
        
        
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
        

        Queue q=new Queue();
        q.add(4);
        q.add(5);
        q.add(6);

        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());

    }
}