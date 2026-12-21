public class reverse_string{
    public static String rs(String s){
        String[] words=s.trim().split("\\s+");  //trim cutss of end and starting extra spaces, and \\s+ cuts off spaces greater than 1
        String ans="";
        for(int i=words.length-1; i>=0; i--){
            ans+=words[i];
            if(i!=0){
                ans+=" ";
            }
        } return ans;
    }
    public static void main(String args[]){
        String s=" Hello    World ";
        System.out.print(rs(s));
    }
}