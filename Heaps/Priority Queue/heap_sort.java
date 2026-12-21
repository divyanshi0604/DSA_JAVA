import java.util.*;
public class heap_sort{  //o(nlogn)
    public static void heapify(int arr[], int i, int size){
        int left=2*i+1;
        int right=2*i+2;
        int max=i;

        if(left<size && arr[left]>arr[max]){
            max=left;
        }
        if(right<size && arr[right]>arr[max]){
            max=right;
        }
        if(max!=i){
            int temp=arr[i];
            arr[i]=arr[max];
            arr[max]=temp;

            heapify(arr, i, size);
        }
    }
    public static void sort(int arr[]){
        int n=arr.length;
        //create max heap
        for(int i=n/2; i>=0; i--){
            heapify(arr,i, n);
        }

        //push largest element at end
        for(int i=n-1; i>=0; i--){
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;

            heapify(arr,0, i);
        }
    }
    public static void main(String args[]){
        int arr[]={1,2,4,5,3};
        sort(arr);
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }
}