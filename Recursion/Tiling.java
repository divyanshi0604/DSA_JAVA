public class Tiling{
    public static int tile(int n){
        if(n==0 || n==1){   //base case
            return 1;
        }
        int horizontal_way=tile(n-1);
        int vertical_way=tile(n-2);
        int total_way=horizontal_way+vertical_way;
        return total_way;
    }

    public static void main(String args[]){
        System.out.print(tile(3));
    }
}