import java.util.Arrays;
public class MinMaxArray {
    public static void main(String[] args) {
        int[] arr = {12, 3, 5, 7, 19};
        int min = arr[0], max = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        System.out.println("Smallest Element: " + min);
        System.out.println("Largest Element: " + max);
    }
}
