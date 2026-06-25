package tu03;
import java.util.*;
public class FactorialCaculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What integer you want to calculate factorial for? ");
        int inter= sc.nextInt();
        long fac=1;
        for(int i=1; i<=inter; i++){
            fac*=i;
        }
        System.out.println("Factorial of "+inter+" is "+fac);
    }
}
