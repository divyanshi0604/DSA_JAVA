public class binary_string{
    public static void binary_str(int n, int lastPlace, String str){
        //basecase
        if(n==0){
            System.out.println(str);
            return;
        }

        //nth place 0 then nex place can be 0and 1
        if(lastPlace==0){  //for n-1 place i.e next place after nth place 
            binary_str(n-1, 0, str+"0");
            binary_str(n-1, 1, str+"1");
        }
        // nth place 1 the next place can only be 0
        else{
            binary_str(n-1, 0, str+"0");
        }

    }
    public static void main(String args[]){
        
        binary_str(3, 0, "");
    }
}