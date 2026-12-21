public class circular_queue{
    static class Queue{
        static int size;
        static int rear;
        static int arr[];
        static int front;

        Queue(int n){
            rear=-1;
            arr=new int[n];
            size=n;
            front=-1;
        }
    
    public static boolean isEmpty(){
        return rear==-1 && front==-1;  //both -1 when queue is empty
    }

    public static boolean isFull(){
         return front==(rear+1)%size;  //front and circular rear becomes same, means no space left for adding more elements
        
    }

    public static void add(int data){
        if(isFull()){
            System.out.println("queue is full");
            return;
        }
        if(front==-1){  //adding first element
            front=0;
        }
        rear=(rear+1)%size;  //rear becomes circukar eg: (2+1)%3=0
        arr[rear]=data; //add data
        
    }

    public static int remove(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }

        int result=arr[front];
        if(front==rear){   //when front end rear become same make both of them -1 that is empty queue
            front=rear=-1;
        }
        else{
            front=(front+1)%size;  //circular front, when front is at last index eg: (2+1)%3 = 0 it comes at 0th index again
        }
        return result;

    }

    public static int peek(){
        if(isEmpty()){
            System.out.println("is empty");
            return -1;
        }
        return arr[front];  //return wherever the front is its value
    }
}
    public static void main(String args[]){
        Queue q=new Queue(3);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
    
}
