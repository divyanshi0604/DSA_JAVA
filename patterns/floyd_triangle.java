import java.util.*;
public class floyd_triangle{
    public static void main(String args[]){
        int number=1;
        //outside row loop
        for(int i=1; i<=5; i++){
            //inner number loop where no. of values isequal to no. of rows
            for(int j=1; j<=i; j++){
            System.out.print(number + " ");
            number++;
        }
        System.out.println("");
    }
}

}
