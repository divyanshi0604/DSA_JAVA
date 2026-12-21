import java.util.*;
public class binomial_function{
    public static int factorial_f(int n){
        int f=1;
        for(int i=1; i<n; i++){
            f=f*i;
        }
        return f;
    }

    public static int binomial_coeff(int n, int r){
        int fact_n=factorial_f(n);
        int fact_r=factorial_f(r);
        int fact_nmr=factorial_f(n-r);

        int binomial_coeff = fact_n/ (fact_r*fact_nmr);
        return binomial_coeff;
    }

    public static void main(String args[]){
        System.out.println(binomial_coeff(6, 5));
    }
}