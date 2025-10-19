import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 8, 7, 1, 3, 4};

        System.out.println("Original array: " + Arrays.toString(numbers));

        // Use the built-in sort method from the Arrays class
        Arrays.sort(numbers);

        System.out.println("Sorted array: " + Arrays.toString(numbers));
    }
}