public class odd_even{
    public static int oddOrEven(int n){
        if((n & 1)==0){
            System.out.println("even");

        }
        else if((n & 1)==1){
             System.out.println("odd");
        }
        else{
            System.out.println("invalid");
        }return 0;
    } 

    public static void main(String args[]){
        oddOrEven(3);
        oddOrEven(9);
        oddOrEven(4);
    }
}