//Write a Java method multiPrint(int n, char c) that prints n copies of character c. Then,
//write a Java program to use the method to display the triangles and diamonds.

public class Main{

    public static void main (String[] args){

        //triangle
        for(int i = 1; i <=5;i++) {
            multiPrint(i, '*');
            System.out.println();
        }


        //diamond
        int n = 5;

        // Upper half
        for (int i = 1; i <= n; i++) {
            multiPrint(n - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            multiPrint(n - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
    }
}

    public static void multiPrint (int n, char c){

        for (int i = 0; i < n; i++){
            System.out.print( c );;
        }
    }

}

