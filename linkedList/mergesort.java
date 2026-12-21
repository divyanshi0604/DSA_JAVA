import java.util.*;
public class mergesort{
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

    public static Node findmid(Node head){
        Node slow=head;
        Node fast=head.next;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;


    }
    public static Node merge(Node head1, Node head2){
        Node mergedll=new Node(-1);
        Node temp=mergedll;
        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;   
                temp=temp.next;  //pointer increment
                head1=head1.next;  //pointer increment
            }
            else{
                temp.next=head2;
                temp=temp.next;
                head2=head2.next;
            }
        }

        while(head1!=null){  //left over parts or elements
            temp.next=head1;
            temp=temp.next;
            head1=head1.next;
        }

        while(head2!=null){  //left over parts or elements
            temp.next=head2;
            temp=temp.next;
            head2=head2.next;
        }

        return mergedll.next;  //mergedll was temp node so we return nodes after it which is merged and sorted
    }
    public static Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node mid=findmid(head);
        Node righthead=mid.next;
        mid.next=null;

        Node right= mergeSort(righthead);
        Node left= mergeSort(head);

        return merge(right, left);
    }

    public static void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public static void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + "->");
            temp=temp.next;
            
        }System.out.print("null");
    }

    public static void main(String args[]){
        LinkedList ll=new LinkedList();
        addFirst(1);
        addFirst(2);
        addFirst(3);
        addFirst(4);
        addFirst(5);
        //5->4->3->2->1->null

        print();
        System.out.println();
        head=mergeSort(head);
        print();

        

    }
}