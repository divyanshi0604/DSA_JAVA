public class sorted_array{
    public static boolean isSorted(int arr[], int i){
        if(arr[i]==arr.length-1){
            return true; //base case: agar last index that recursion ho gya yaani array sorted hai
        }
        if(arr[i]>arr[i+1]){
            return false; //agar pehle wala element aage wale se bada hua toh false return karenge aage execute nahi karege
        }
        return isSorted(arr, i+1);
    }
    public static void main(String args[]){
        int arr[]={1,2,3,0,5};
        System.out.println(isSorted(arr, 0));
    }
}