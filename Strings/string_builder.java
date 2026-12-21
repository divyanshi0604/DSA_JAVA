public class string_builder{
    public static void main(String args[]){
        StringBuilder sb= new StringBuilder("");
        for(char ch='a'; ch<='z'; ch++){
            sb.append(ch);
        } System.out.println(sb.length());
         System.out.println(sb);
    }
}
//stringbuilder is used where we cannot hange or add into strings as they are immutable
//stringbuilder appends new character into existing string
//whereas str+=ch makes new object everytime increasing TC