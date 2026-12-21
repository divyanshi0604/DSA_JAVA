public class majority_element{
    public static int ME(int arr[]){
        int max_array=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            max_array=Math.max(max_array,arr[i]);
        }

        int[] count= new int[max_array+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }

        int majority=-1;
        for(int i=0; i<count.length; i++){
            if(count[i]>arr.length/2){
                majority=i;
                break;
                
            }
        }return majority;

        
    }

    public static void main(String args[]){
        int[] arr={1,4,1,5,6,1,1};
        System.out.println( ME(arr));
    }
}