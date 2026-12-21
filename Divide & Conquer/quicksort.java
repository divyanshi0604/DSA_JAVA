public class quicksort{
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void Quick_sort(int StartIdx, int EndIdx, int arr[]){
        if(StartIdx>=EndIdx){    //basecase
            return;
        }
        int pivot_idx=Partition(StartIdx, EndIdx, arr);
        Quick_sort(StartIdx, pivot_idx-1, arr);
        Quick_sort(pivot_idx+1, EndIdx, arr);
    }

    public static int Partition(int StartIdx, int EndIdx, int arr[]){
        int pivot=arr[EndIdx]; //set pivot element as last element
        int i=StartIdx-1;  //i is set to be -1 which needs to be incremented and sort left and right elements of pivot element
        for(int j=StartIdx; j<EndIdx; j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                
            }

        }
        i++;
        int temp=pivot;  //now put pivot eleemn to its correct position
        arr[EndIdx]=arr[i];  //swap pivot position to i position 
        arr[i]=temp;
        

        return i;

    } 

    public static void main(String args[]){
        int arr[]={6,3,9,8,2,5};
        Quick_sort(0, arr.length-1, arr);
        printArr(arr);
    }
}