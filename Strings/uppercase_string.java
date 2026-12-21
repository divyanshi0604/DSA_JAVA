public class uppercase_string{
    public static String toUppercase(String str){
        StringBuilder sb=new StringBuilder("");

        //to make first letter of string str capital
        char ch=Character.toUpperCase(str.charAt(0));

        
        for(int i=0; i<str.length();i++){
            //if character at space and index is less than final length/space
            if(str.charAt(i)==' ' && i<str.length()-1){
                //add space
                sb.append(str.charAt(i));
                //increement position
                i++;
                //convert next letter to uppercase
                sb.append(Character.toUpperCase(str.charAt(i)));

            }
            else{
                sb.append(str.charAt(i));
            }
        } return sb.toString();


    }

    public static void main(String args[]){
        String str=" hi, i am divyanshi!";
        System.out.println(toUppercase(str));
    }


}