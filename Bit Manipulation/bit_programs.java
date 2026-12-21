public class bit_programs{
    public static int get_ith_bit(int n, int i){
        int bitmask=1<<i;
        if((n & bitmask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }

    public static int set_ith_bit(int n, int i){
        int bitmask=1<<i;
        return n|bitmask;
    }

    public static int clear_ith_bit(int n, int i){
        int bitmask=~(1<<i);
        return n & bitmask;
    }
    
    public static int update_ith_bit(int n, int i, int nb){
        //clasic update through set and clear function
        // if (nb==0){
        //     return clear_ith_bit(n,i);
        // }
        // else{
        //     return set_ith_bit(n,i);
        // }


        // update ith bit without using clear and set function
        n=clear_ith_bit(n,i);
        int bitmask=nb<<i;
        return n | bitmask;
    }

    public static int clear_last_ith_bit(int n, int i){
        int bitmask= ~0<<i;
        return n & bitmask;

    }

    public static int clear_rangeOf_bit(int n, int i, int j){
        int a= ~0<<(j+1);
        int b=(1<<i)-1;
        int bitmask=a|b;
        return n & bitmask;
    }

    public static boolean check_power_Of2(int n){
        if((n & (n-1))==0){
            return true;
        }return false;
    }

    public static int count_set_bit(int n){
        int count=0;
        while(n>0){
            if((n & 1)!=0){ //check lsb if it is 1, only then count ++

                count++;
            }
        }return count;

    }

    public static void main(String args[]){
        System.out.println(count_set_bit(10));
    }
}