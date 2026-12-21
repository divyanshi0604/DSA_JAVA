public class remove_cycle{
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;
    
    public static boolean is_cycle(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;  //+1
            fast=fast.next.next; //+2

            if(fast==slow){
                return true; //cycle exists
            }
            
        }return false;
    }
    public static void rem_cycle(){
        //detect cycle
        boolean cycle=false;
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        } if(cycle ==false){
            return;
        }

        //find the slow-fast node meeting point
        slow=head;
        Node prev=null;  //last node
        while(slow!=fast){
        prev=fast;
        slow=slow.next;
        fast=fast.next;
    }

    //removing cycle-> last.next=null
    prev.next=null; 
    }
    public static void main(String args[]){
        head=new Node(1);
        head.next=new Node(2);
        Node temp=head.next;
        head.next.next=new Node(3);
        head.next.next.next=temp;
        

        System.out.println(is_cycle());
        rem_cycle();
        System.out.println(is_cycle());
    }
}