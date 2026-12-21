public class mergeSort{
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void sort(int StartIdx, int EndIdx, int arr[]){
        if(StartIdx>EndIdx || StartIdx==EndIdx){ //base case
            return;
        }

        int mid=(StartIdx+EndIdx)/2;
        sort(StartIdx, mid, arr);
        sort(mid+1, EndIdx, arr);

        merge_sort(StartIdx, mid, EndIdx, arr); //new function
    }

    public static void merge_sort(int StartIdx, int mid, int EndIdx, int arr[]){
        int temp[]=new int[EndIdx-StartIdx+1]; //size of array: right end -left end +1, eg: 6-0+1
        int i=StartIdx;  //idx for first sorted part
        int j=mid+1;  //idx for second sorted part
        int k=0;  //idx for temperoray array
        while(i<=mid && j<=EndIdx){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

    //bache huye elements ko add kro ab
    //right
    while(i<=mid){
        temp[k]=arr[i];
        i++; k++;
    }
    //left
    while(j<=EndIdx){
        temp[k]=arr[j];
        j++; k++;
    }

    //copy temperory array to original array
    for(k=0, i=StartIdx; k<temp.length; k++, i++){
        arr[i]=temp[k];
    }
    }

    public static void main(String args[]){
        int arr[]={2,4,6,3,5,9,15,0};
        sort(0, arr.length-1, arr);
        printArr(arr);
    }
}