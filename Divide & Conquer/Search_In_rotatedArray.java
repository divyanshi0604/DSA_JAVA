public class Search_In_rotatedArray{
    public static int search(int sidx, int eidx, int arr[], int target){
        //base case
        if(sidx>eidx){   //invalid target: not in array
            return -1;
        }

        int mid=(sidx+eidx)/2;

        if(arr[mid]==target){
            return mid;
        }
        //mid on line 1
        if(arr[sidx]<=arr[mid]){
            if(arr[sidx]<=target && target<arr[mid]){
                return search(sidx, mid-1, arr, target);
            }
            else{
                return search(mid+1, eidx, arr, target);
            }
        }
        //mid on line 2
        else{
            if(arr[mid]<target && target<=arr[eidx]){
                return search(mid+1, eidx, arr, target);
            }
            else{
                return search(sidx, mid-1, arr, target);
            }

        }

    }
    public static void main(String args[]){
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
        System.out.print(search(0, arr.length-1, arr, target));
    }
}