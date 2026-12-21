public class first_occurence{
    public static int fo(int[] arr, int key, int i){
        if(i==arr.length){  //base case
            return -1;
        }
        if(arr[i]==key){
            return i;
        }

        return fo(arr, key, i+1);
    }
    public static void main(String args[]){
        int arr[]={1,5,6,2,8,0};
        int key=2;
        System.out.println(fo(arr, key, 0));
    }
}