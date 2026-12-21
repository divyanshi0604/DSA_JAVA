public class DoubleLL{
    public static class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
            
        }

    }
    public static Node head;
    public static Node tail;
    public static int size;

    public static void addFirst(int data){
        Node newnode=new Node(data);
        if(head==null ){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }

    public static int removeFirst(){
        if(head==null){
            System.out.println("list is empty");
            return Integer.MIN_VALUE;

        }
        if(size==1){
            int val=head.data;
            head=tail=null;
            size--;
            return val;
        }
        int val=head.data;
        head=head.next;
        head.prev=null;
        size--;
        return val;
    }

    public static void reverseDLL(){
        Node curr=head;
        Node prev=null;
        Node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            curr.prev=next;

            prev=curr;
            curr=next;
        }
        head=prev;

    }

    public static void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + "<->");
            temp=temp.next;
        }System.out.print("null");
        System.out.println();
    }
    public static void main(String args[]){
        DoubleLL dll=new DoubleLL();
        dll.addFirst(1);
        dll.addFirst(2);
        dll.addFirst(3);
        dll.addFirst(4);

        dll.print();

        dll.removeFirst();
        dll.print();

        reverseDLL();
        dll.print();
    }
}