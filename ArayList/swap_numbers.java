import java.util.*;
public class swap_numbers{
    public static void swap(ArrayList<Integer> list){
        int temp=list.get(1);
        list.set(1, list.get(3));
        list.set(3, temp);
    }
    public static void main(String args[]){
    ArrayList<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(5); //swap with 3
        list.add(9);
        list.add(3);
        list.add(6);
        
        swap(list);
        System.out.println(list);
}
}