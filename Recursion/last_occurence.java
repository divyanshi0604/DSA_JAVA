public class last_occurence{
    public static int lo(int arr[], int key, int i){
        if(i==arr.length){
            return -1;
        }

        int isfound=lo(arr, key, i+1); //to check for last occurence first

        if (isfound!=-1){
            return isfound;
        }
        if(arr[i] ==key){
            return i;
        }
        return isfound;
    }
    public static void main(String args[]){
        int arr[]={2,5,1,4,8,1,5,0};
        int key=5;
        System.out.println(lo(arr, key, 0));
    }
}