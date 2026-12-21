
public class zigzag{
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

    public static void zigzag(){
        if(head==null || head.next==null){
            return;
        }
        //step 1: find mid

        Node slow=head;
        Node fast=head.next;  //1st half ka last node mid aana chahiye
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        Node mid=slow;

        //2nd step: reverse 2nd half of ll
        Node curr=mid.next;
        mid.next=null;
        Node prev=null;
        Node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        

        //3rd step: alternate merging
        Node lefthead=head;
        Node righthead=prev; //because prev is head of second half
        Node nextLeft; Node nextRight;

        while(lefthead!=null && righthead!=null){
            nextLeft=lefthead.next;
            lefthead.next=righthead;
            nextRight=righthead.next;
            righthead.next=nextLeft;

            righthead=nextRight;  //ptr update 
            lefthead=nextLeft;
        }

    }
    public static void addLast(int data){
        //step1=create a node
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }
        
        //step2=tail.next=newnode
        tail.next=newnode;
        //step3=newnode=tail
        tail=newnode;
    }

    public static void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }System.out.print("null");
}
    public static void main(String args[]){
        zigzag ll=new zigzag(); //class name to define object for linked list 
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);

        ll.print();
        ll.zigzag();
        System.out.println();
        ll.print();

    }
}