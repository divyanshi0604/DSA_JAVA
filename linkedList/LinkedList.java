public class LinkedList{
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

    public void addFirst(int data){
        //step1=create new node
        //class object=new class()
        Node newnode=new Node(data);
        size++;
        //base case
        if(head==null){
            head=tail=newnode;
            return;
        }
        
        //step2= newnode next=head
        newnode.next=head;
        //step3=head=newnode
        head=newnode;
    }

    public void addLast(int data){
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
    public void add(int idx, int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newnode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }

        newnode.next=temp.next;
        temp.next=newnode;

    }
    public static int removeFirst(){
        if(size==0){
            System.out.println("list is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        //store data of head into val
        int val=head.data;
        //next of current head becomes head now
        head=head.next;
        size--;
        return val;
    }

    public static int removeLast(){
        if(size==0){
            System.out.println("list is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        Node prev=head;//initializing with head
        //index of prev node= size-2
        for(int i=0; i<size-2; i++){
            prev=prev.next; //prev next hota jayga jab tak index size-2 na aa jaye

        }
        int val=tail.data; //tail.data 
        prev.next=null;
        tail=prev;
        size--;
        return val;
    }

    public int iterative_search(int key){
        int i=0;
        Node temp=head;
        
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++; 
        }
        //if not found 
        return -1;
    }

    ////recursive search ques start
    public static int helper(Node head, int key){
        if(head==null){
            return -1;
        }

        if(head.data==key){
            return 0;
        }
        int idx= helper(head.next, key);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    public static int recSearch(int key){
        return helper(head, key);
    }
    //recursive search ques end

    public void revLL(){
        Node prev=null;
        Node curr=tail=head;
        Node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    public void deleteNthfromEnd(int n){
        int sz=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next; //traverse
            sz++; //calculate size
        }
        if(n==sz){ //n is last
            head=head.next;  //remove first, next becomes head
            return;
        }

        int i=0;
        Node prev=head;
        int iToFind=sz-n;   //index from start
        while(i<iToFind){
            prev=prev.next; 
            i++;
        }
        prev.next=prev.next.next;  //next of previous becomes next of next
        return;
    }

    //palindrome start 
    //slow fast function
    public Node FindMid(Node head){   //returning node
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;  //+1
            fast=fast.next.next;  //+2
        }
        return slow;
    }
    public boolean palindrome(){
        if(head==null || head.next==null){
            return true;
        }

        //find middle
        Node mid=FindMid(head);
        
        //reverse 2ndd half
        Node prev=null;
        Node curr=mid;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        } 

        //compare right and left
        Node right=prev;
        Node left=head;
        while(right!=null){
            if(left.data!=right.data){
                return false;
            }
            right=right.next;
            left=left.next;
        } return true;
    }

    
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }System.out.println("null");
    }
    public static void main(String args[]){
        LinkedList ll=new LinkedList();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(3);
        ll.addLast(4);

        ll.add(2,9);

        ll.print();
        System.out.println(size);
        

        System.out.println(ll.iterative_search(3));
        System.out.println(ll.iterative_search(10));
        
        System.out.println(recSearch(3));

        ll.revLL();
        ll.print();

        ll.deleteNthfromEnd(3);
        ll.print();

        System.out.println(ll.palindrome());
    }
}