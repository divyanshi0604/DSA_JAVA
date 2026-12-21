public class find_subsets{
    public static void subsets(String str, String ans, int i){
        if(i==str.length()){                 //base case
            if(ans.length()==0){
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }

        //recursion choice yes, then add character
        subsets(str, ans+str.charAt(i), i+1);

        //recurson choice no, then dont add character
        subsets(str, ans, i+1);
    }
    public static void main(String args[]){
        String str="abc";
        subsets(str, "", 0);
    }
}