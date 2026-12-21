public  class backtracking_arrays{
    public static void backtrack(int arr[], int i, int value){
        if(i==arr.length){   //base case
            printarr(arr);
            return;
        }

        arr[i]=value; //recursion function
        backtrack(arr, i+1, value+1);
        arr[i]=arr[i]-2;  //after return backtracking function
    }

    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }System.out.println();
    }
    public static void main(String args[]){
        int arr[]=new int[5];
        backtrack(arr, 0, 1);
        printarr(arr);
    }
}