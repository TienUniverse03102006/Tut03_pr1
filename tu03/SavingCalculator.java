package tu03;

import java.util.Scanner;

public class SavingCalculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("How much money? ");
        double m= sc.nextDouble();
        System.out.print("How many years do you want to deposit your money? ");
        int y= sc.nextInt();
        System.out.print("What's the interest rate (%)? ");
        double x = sc.nextDouble();
        for(int i=1; i<=y; i++){
            m+=(m*x/100);
        }
        System.out.printf("After "+y+" years, you'll receive %.2f",m);
    }
}
