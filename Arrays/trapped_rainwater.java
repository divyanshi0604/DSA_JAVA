import java.util.*;
public class trapped_rainwater{
    public static int Tr(int Height[]){
        
        int[] leftmax_bound=new int[Height.length];
        leftmax_bound[0]=Height[0];
        for(int i=1; i<Height.length; i++){
            leftmax_bound[i]=Math.max(leftmax_bound[i-1], Height[i]);
        }


        int[] Rightmax_bound=new int[Height.length];
        Rightmax_bound[Height.length-1]=Height[Height.length-1];
        for(int i=Height.length-2; i>=0; i--){
            Rightmax_bound[i]=Math.max(Rightmax_bound[i+1], Height[i]);
        }

        int trapped_water=0;
        for(int i=0; i<Height.length; i++){
            int water_level= Math.min(leftmax_bound[i], Rightmax_bound[i]);
            trapped_water= trapped_water+(water_level - Height[i]);
        }return trapped_water;

    }
    public static void main(String args[]){
        int Height[]={4,2,0,6,3,2,5};
        System.out.println(Tr(Height));
    }
}