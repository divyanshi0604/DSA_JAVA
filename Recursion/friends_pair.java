public class friends_pair{
    public static int number_of_ways(int n){
        //basecase
        if(n==1||n==2){
            return n;
        }
        //single
        int fnm1=number_of_ways(n-1);
        

        //pair
        int fnm2=number_of_ways(n-2);
        int ways=(n-1)*fnm2;

        int total_ways=fnm1+ways;
        return total_ways;
    }
    public static void main(String args[]){
        int n=3;
        System.out.println(number_of_ways(n));
    }
}