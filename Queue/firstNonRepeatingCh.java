import java.util.*;
public class firstNonRepeatingCh{
    public static void FirstNonRepeatingCharacter(String str){
        int freq[]=new int[26];
        Queue<Character> q=new LinkedList<>();
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            q.add(ch);  //queue m character add krdiya
            freq[ch-'a']++; //character ki frequency nikal kar, agle k liye check krne k liye ++ krdiya

            while(!q.isEmpty() && freq[q.peek()-'a']>1){ //top wale character ki frequency agar 1 se jyada h toh remove krdo
                q.remove();
            }

            if(q.isEmpty()){
                System.out.println(-1+" ");
            }
            else{
                System.out.println(q.peek());
            }
            System.out.println();

        }
    }
    public static void main(String args[]){
        String str="aabccxb";
        FirstNonRepeatingCharacter(str);
    }
}