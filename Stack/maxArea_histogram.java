import java.util.*;
public class maxArea_histogram{
    public static void max_Area(int arr[]){
        int nsr[]=new int[arr.length];
        int nsl[]=new int[arr.length];
        int maxArea=0;
        Stack<Integer> s=new Stack<>();
        //next smaller right
        
        for(int i=arr.length-1; i>=0; i--){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]= arr.length; //to most right that is n
            }
            else{
                nsr[i]=s.peek(); //top
            }
            s.push(i);
        }
        //next smaller left

        s=new Stack<>();
        for(int i=0; i<arr.length; i++){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]= -1; //to most right that is n
            }
            else{
                nsl[i]=s.peek(); //top
            }
            s.push(i);
        }
        //max area
        for(int i=0; i<arr.length; i++){
            int height=arr[i];
            int width=nsr[i]-nsl[i]-1;
            int area=height*width;
            maxArea=Math.max(maxArea,area);
        }

        System.out.println(maxArea);

    }
    public static void main(String args[]){
        int arr[]={2,1,5,6,2,3};
        max_Area(arr);
    }
}