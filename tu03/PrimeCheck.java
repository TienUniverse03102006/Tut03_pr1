package tu03;

import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int pri= sc.nextInt();
        if(pri<=1){
            System.out.println("It is not a prime number");
            return;
        }
        int ct=0;
        for(int i=1; i<=pri; i++){
            if(pri%i ==0){
                ct++;
            }
        }
        if(ct==2){
            System.out.println("It is a prime number.");
        }else{
            System.out.println("It is not a prime number.");
        }

    }
}
