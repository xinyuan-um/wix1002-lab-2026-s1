//Write a Java method that accepts an array of 10 integers. The method should reverse
//the integer in the array. Example, if the number is 1234, the number will change to
//4321.

import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] numbers = new int [10];

        System.out.println("Enter 10 integers: ");

        for (int i = 0; i < numbers.length; i++ ){
            numbers[i] = input.nextInt();
        }

        reverse(numbers);

    }

    public static void reverse (int[] num){

        for (int i = 0; i < num.length; i++){

            int number = num[i];
            int reversed = 0;

            while (number != 0){
                int digit = number%10;
                reversed = reversed * 10 + digit;
                number = number/10;
            }

            num [i] = reversed;

        }
        for (int i = 0; i < num.length; i++){
            System.out.print(num[i] + " ");
        }


    }

}
