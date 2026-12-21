import java.util.*;
public class maximum{
    public static int maximum_element(ArrayList<Integer> list){
        int max=Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++){
            if(max<list.get(i)){
                max=list.get(i);
            }
        } return max;
    }
    public static void main(String args[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(4);
        list.add(3);
        list.add(6);
        list.add(5);
        list.add(9);

        System.out.println(maximum_element(list));
    }
}