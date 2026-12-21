import java.util.*;
public class heap{
    static class Heap_properties{
        ArrayList<Integer> arr=new ArrayList<>();

        public void add(int data){

            arr.add(data);  //add node at the very end
            int x=arr.size()-1;  //track its index
            int parent=(x-1)/2; //track index of x's parent

            while(arr.get(x)<arr.get(parent)){  //swap values of x(child) & parent
                int temp=arr.get(x);
                arr.set(x, arr.get(parent));
                arr.set(parent, temp);

                x=parent;   
                parent=(x-1)/2;
            }
        }

        public int peek(){  //top of heap 
            return arr.get(0);
        }

        private void heapify(int i){   //correct the order of disturbed heap -> left<root<right
            int minIdx=i;
            int left=2*i+1;
            int right=2*i+2;

            if(left<arr.size() && arr.get(minIdx)>arr.get(left)){
                minIdx=left;
            }
            if(right<arr.size() && arr.get(minIdx)>arr.get(right)){
                minIdx=right;
            }

            if(minIdx!=i){  //if minidx is not i swap minidx with the smaller value
                int temp=arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
            
        }
        public int remove(){
            
            int temp=arr.get(0); //swap 1st and last node
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            arr.remove(arr.size()-1); //remove last node

            heapify(0); //fix heap
            return temp;   
            }

    public boolean isEmpty(){
        return arr.size()==0;
    }
}

    public static void main(String args[]){
        Heap_properties h=new Heap_properties();
        h.add(2);
        h.add(1);
        h.add(8);
        h.add(5);

        while(!h.isEmpty()){
            System.out.println(h.peek());
            h.remove();
        }
    }

}