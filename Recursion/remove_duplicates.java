public class remove_duplicates{
    public static void rem_dup(String str, int indx, boolean map[], StringBuilder newstr ){
        if (indx==str.length()){
            System.out.println(newstr);
            return;
        }

        char current_char=str.charAt(indx);
        if (map[current_char-'a']==true){          //map is array of size 26, containing all alphabets, jis bhi currentchar m se a ko minus krenge toh uska index mil jayga
            //if already true means duplicate exist
            rem_dup(str, indx+1 , map, newstr);
        }
        else{
            //add the character in new string and mark that character true in map
            map[current_char-'a']=true;
            rem_dup(str, indx+1 , map, newstr.append(current_char));
        }
    }
    public static void main(String args[]){
        String str="appnnacollege";
       rem_dup(str, 0, new boolean[26], new StringBuilder(""));
    }
}