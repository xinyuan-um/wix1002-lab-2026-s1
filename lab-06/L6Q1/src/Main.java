public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {

            System.out.println(triangularNumber(i));
        }

    }

    public static int triangularNumber(int n) {

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum = sum + i;
        }
        return sum;
    }
}