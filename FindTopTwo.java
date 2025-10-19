import java.util.Arrays;

public class FindTopTwo {
    public static void main(String[] args) {
        int[] numbers = {45, 12, 89, 2, 67, 34, 99, 23};

        // Sort the array in ascending order
        Arrays.sort(numbers);

        System.out.println("Sorted Array: " + Arrays.toString(numbers));
        System.out.println("Smallest 2 numbers are: " + numbers[0] + " and " + numbers[1]);
        System.out.println("Largest 2 numbers are: " + numbers[numbers.length - 1] + " and " + numbers[numbers.length - 2]);
    }
}