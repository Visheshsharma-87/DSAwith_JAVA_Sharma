import java.math.BigInteger;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        BigInteger factorial = BigInteger.ONE; // Initialize factorial as 1

        for (int i = 1; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i)); // Multiply using BigInteger
        }

        System.out.println("Factorial of " + n + " is: " + factorial);
    }
}
