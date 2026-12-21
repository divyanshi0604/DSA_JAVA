import java.util.*;
public class pairsum2{
    public static boolean pairsum(ArrayList<Integer> list, int target){
        int breakpt=-1;
        int n=list.size();
        for(int i=0; i<n-1; i++){
            if(list.get(i+1)<list.get(i)){
                breakpt=i;
                break;
            }
        }

        int leftptr=breakpt+1;  //smallest
        int rightptr=breakpt; //largest

        while(leftptr!=rightptr){
            if(list.get(leftptr)+list.get(rightptr)==target){
                return true;
            }
            else if(list.get(leftptr)+list.get(rightptr)<target){
                leftptr=(leftptr+1)%n;
            }
            else{
                rightptr=(n+rightptr-1)%n;
            }
        }
        return false;

    }
    public static void main(String args[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
    
        int target=20;

        System.out.println(pairsum(list, target));
    }
}