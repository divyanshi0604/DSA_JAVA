import java.util.*;
public class hasmap{
    public static void main(String args[]){
        HashMap<String, Integer> hm=new HashMap<>();
        hm.put("India", 100);
        hm.put("china" , 150);
        hm.put("nepal", 5);
        System.out.println(hm);

        System.out.println(hm.get("India"));
        hm.containsKey("India");
        hm.remove("India");
        System.out.println(hm);
        System.out.println(hm.size());
        // hm.clear();
        // System.out.println(hm.isEmpty());

        hm.put("bhutan", 10);
        hm.put("myanmar", 15);

        //hashmap using set
        Set<String> keys=hm.keySet();

        for(String k:keys){
            System.out.println("key"+k+",value=" + hm.get(k));
        }

    }
}