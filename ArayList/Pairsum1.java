import java.util.*;
public class Pairsum1{
    public static boolean pairsum(ArrayList<Integer> list, int target){
        //method1: brute force o(n^2)
        // for(int i=0; i<list.size(); i++){
        //     for(int j=i+1; j<list.size(); j++){
        //         if(list.get(i) + list.get(j) ==target){
        //             return true;
        //         }
        //     }
        // } return false;

        //method2: 2 pointer approach 
        int leftptr=0;
        int rightptr= list.size()-1;
        while(leftptr<rightptr){
            //case1
            if(list.get(leftptr)+list.get(rightptr)==target){
                return true;
            }
            else if(list.get(leftptr)+list.get(rightptr)<target){
                leftptr++;
            }
            else{
                rightptr--;
            }
        } return false;
    }
    public static void main(String args[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        int target=5;

        System.out.println(pairsum(list, target));
    }
}