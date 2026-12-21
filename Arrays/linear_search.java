public class linear_search{
    public static int array_as_LS(int Numbers[], int key){
        for(int i=0; i<Numbers.length; i++){
            if(Numbers[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        int Numbers[]={2,4,10,5,6,1,0};
        int key=10;
        int index=array_as_LS(Numbers, key);
        if(index==-1){
            System.out.println("key not found");
        }
        else{
            System.out.println("key is" + index);
        }

    }
}