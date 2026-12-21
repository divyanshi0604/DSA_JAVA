public class fibonacci{
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        int fnm1=fib(n-1);  //recursion function 1
        int fnm2=fib(n-2);   //recursion fuction 2
        return fnm1+fnm2;
    }
    public static void main(String args[]){
        int n=25;
        System.out.println(fib(n));
    }
}