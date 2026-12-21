public class string_compression{
    public static String Sc(String str){
        String new_str=" ";  //empty string to store new compressed string

        for(int i=0;i<str.length()-1; i++){
            Integer count = 1;  //integer class because this count number will be added to new str, and has to be converted to string
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
            }

            //ab jo ith index pe char hai usko new_str m add krdo
            new_str+=str.charAt(i);
            if(count>1){
                new_str+=count.toString();
            }
            

        } return new_str;

    }
    public static void main(String args[]){
        String str="aaabbcccdd";
        System.out.println(Sc(str));
    }
}