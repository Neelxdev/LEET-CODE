import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class FactorialInput {

    public static long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (using Scanner): ");
        int numScanner = sc.nextInt();

        if (numScanner < 0) {
            System.out.println("Factorial is undefined for negative numbers.");
        } else {
            long res1 = calculateFactorial(numScanner);
            System.out.println("Factorial of " + numScanner
                    + " (using Scanner) is: " + res1);
        }
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.print("\nEnter a number (using BufferedReader): ");
        int numBuffered = Integer.parseInt(br.readLine().trim());

        if (numBuffered < 0) {
            System.out.println("Factorial is undefined for negative numbers.");
        } else {
            long res2 = calculateFactorial(numBuffered);
            System.out.println("Factorial of " + numBuffered
                    + " (using BufferedReader) is: " + res2);
        }
    }
}