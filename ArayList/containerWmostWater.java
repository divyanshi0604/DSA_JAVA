
import java.util.*;
//two pointer method //time complexity o(n)
public class containerWmostWater{
    public static int container_pairs_two_pointer(ArrayList<Integer> height){
        int max_water=0;
        int left_pointer=0;
        int right_pointer=height.size()-1;
        while(left_pointer<right_pointer){
            int ht=Math.min(height.get(left_pointer), height.get(right_pointer));
            int width=right_pointer-left_pointer;
            int water=ht*width;
            max_water=Math.max(max_water,water);
            if(height.get(left_pointer)<height.get(right_pointer)){
                left_pointer++;
            }
            else {
                right_pointer--;
            }
        } return max_water;
    }
    //brute force method //time complexity o(n^2)
    public static int container_pairs_brute_force(ArrayList<Integer> height){
        int max_water=0;
        for(int i=0; i<height.size(); i++){
            for(int j=i+1; j<height.size(); j++){
                int ht=Math.min(height.get(i), height.get(j));
                int width=j-i;
                int water=ht*width;
                if(max_water<water){
                    max_water=water;
                }

            }
        }return max_water;
    }
    public static void main(String args[]){
        ArrayList<Integer> height=new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(container_pairs_brute_force(height));
        System.out.println(container_pairs_two_pointer(height));
    }
}