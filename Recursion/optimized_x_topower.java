public class optimized_x_topower{
    public static int x_to_power(int a, int n){
        if(n==0){          //base condition
            return 1;
        }

        int halfpower=x_to_power(a, n/2);    //function calling
        int halfPowerSq=halfpower*halfpower;
        if(n%2!=0){
            halfPowerSq=a*halfPowerSq;
        }
        return halfPowerSq;
    }

    public static void main(String args[]){
        int a=2;
        int n=5;
    System.out.println(x_to_power(a,n));
    }
}