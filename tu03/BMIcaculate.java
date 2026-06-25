package tu03;
import java.util.*;
public class BMIcaculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your weight (kg): ");
        double w=sc.nextDouble();
        System.out.print("Enter your height (m):  ");
        double h=sc.nextDouble();
        double BMI= w/Math.pow(h,2);
        System.out.printf("Your BMI: %.2f (kg/m2)",BMI);
    }
}
