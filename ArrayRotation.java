import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter rotation count: ");
        int k = sc.nextInt();
        k %= n;

        System.out.println("Rotated Array:");
        for (int i = k; i < n; i++) System.out.print(arr[i] + " ");
        for (int i = 0; i < k; i++) System.out.print(arr[i] + " ");
    }
}
