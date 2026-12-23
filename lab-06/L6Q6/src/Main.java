//Write a Java method that determine whether a number is a palindromic prime and
//another method that determine whether a number is emirp (the number is a prime
//number and the reverse also a prime number and is not palindromic prime). Then,
//write a Java program to use the methods to display the first 20 palindromic prime and
//emirp.

public class Main {

    public static void main(String[] args) {

        int count = 0;
        int num = 2;

        // Display first 20 palindromic primes
        System.out.println("First 20 Palindromic Primes:");

        while (count < 20) {
            if (isPalindromicPrime(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }

        System.out.println();

        // Reset variables
        count = 0;
        num = 2;

        // Display first 20 emirps
        System.out.println("First 20 Emirps:");

        while (count < 20) {
            if (isEmirp(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }

        System.out.println();
    }

    // Check whether a number is prime
    public static boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static int reverse(int n) {

        int reversed = 0;

        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n = n / 10;
        }

        return reversed;
    }

    public static boolean isPalindromicPrime(int n) {

        if (isPrime(n) && n == reverse(n)) {
            return true;
        }
        else {
            return false;
        }
    }

    public static boolean isEmirp(int n) {

        int reversed = reverse(n);

        if (isPrime(n) && isPrime(reversed) && n != reversed) {
            return true;
        }
        else {
            return false;
        }
    }
}