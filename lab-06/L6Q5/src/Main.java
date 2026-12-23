//Write a Java method that accepts three parameters, the method will compare whether
//the third parameter value is equal to the multiplication of parameter 1 and parameter
//2. Then, write a Java multiplication game for any random number within 0 – 12.
//Example Output:

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);

        int score = 0;

        while (true) {

            int a = random.nextInt(13);
            int b = random.nextInt(13);

            System.out.println("Enter negative number to quit.");
            System.out.print(a + " x " + b + " = ");
            int answer = input.nextInt();

            if (answer < 0) {
                break;
            }

            if (checkanswer(a, b, answer)) {
                score++;
            }
        }

        System.out.println("Your score is " + score);
    }

    public static boolean checkanswer(int a, int b, int answer) {
        if (a * b == answer) {
            return true;
        }
        else {
            return false;
        }
    }
}