//Write a Java method that implements Euclidean Algorithm to return the greatest
//common divisor of two positive integers. Then, write a program to get the GCD for
//(24, 8) and (200, 625).


import java.util.*;
public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int a = input.nextInt();

        System.out.print("Enter the second number: ");
        int b = input.nextInt();

        int result = gcd(a, b);
        System.out.println("GCD is: " + result);
    }

    public static int gcd (int a, int b){
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}