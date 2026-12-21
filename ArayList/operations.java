import java.util.*;
public class operations{
    public static void main(String args[]){
        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<String> list2=new ArrayList<>();
        ArrayList<Boolean> list3=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(3);
        list1.add(5);

        list1.add(1,9); //adding eement 9 at index 1
        System.out.println(list1); //adding all elements in arraylist
        System.out.println(list1.get(2));  //getting the element by index
        list1.remove(3); //removing element by index
        System.out.println(list1);
        list1.set(2,10);   //setting new element 10 in place of index 2
        System.out.println(list1);
        System.out.println(list1.contains(3));  //checking if the list contains element 3


    }
}