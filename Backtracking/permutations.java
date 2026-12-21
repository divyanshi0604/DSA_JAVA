public class permutations{
    public static void permutation(String str, String ans){
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0; i<str.length(); i++){
            char current=str.charAt(i);
            //abcde=> "ab" + "de"= abde
            String newStr=str.substring(0, i) + str.substring(i+1);
            permutation(newStr, ans+current);   //for each new string 
        }

    }
    public static void main(String args[]){
        String str="abc";
        permutation(str, "");
    }
}