public class Majority_Frequency {
    public static int majorityElement(int[] nums) {
        int majoritycount=nums.length/2;
        for(int i=0; i<nums.length; i++){
            int frequency=0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    frequency+=1;
                }
            }
            if(frequency>majoritycount){
                return nums[i];
            } 
        }  
        return -1;
    } 
    public static void main(String arg[]){
        int nums[]={1,3,3,2,1,1,4,1,1};
        System.out.println(majorityElement(nums));
    }
}