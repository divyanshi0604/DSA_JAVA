public class substring{
    public static String substring(String str, int Starting_index, int Ending_index){
        String substring="";
        for(int i=Starting_index; i<Ending_index; i++){
            substring+=str.charAt(i);
            
        }
        return substring;
    }

    public static void main(String args[]){
        String str="HelloWorld";
        //built in function for printing substring
        System.out.println(str.substring(5,10));
        
        System.out.println(substring(str,0,5));
    }
}