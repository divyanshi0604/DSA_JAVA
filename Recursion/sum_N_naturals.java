public class sum_N_naturals{
    public static int sum(int n){

        if(n==1){
            return 1;
        }

        int snm=sum(n-1);
        int sn=n+snm;
        return sn;
    }
    public static void main(String args[]){
        int n=10;
        System.out.print(sum(n));
    }
}