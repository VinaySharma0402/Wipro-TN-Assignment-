import java.util.Arrays;

public class EvenOddSort {
    public static void main(String[] args) {
        int[] numbers = {3, 2, 1, 4, 5, 8};

        System.out.println("Original Array: " + Arrays.toString(numbers));
        
        int left = 0; // Pointer starting from the beginning
        int right = numbers.length - 1; // Pointer starting from the end

        // Keep going until the pointers meet or cross
        while (left < right) {
            // Find the first odd number from the left
            while (numbers[left] % 2 == 0 && left < right) {
                left++;
            }
            
            // Find the first even number from the right
            while (numbers[right] % 2 != 0 && left < right) {
                right--;
            }

            // If left is still less than right, we have an odd on the left and an even on the right.
            // TIME TO SWAP!
            if (left < right) {
                int temp = numbers[left];
                numbers[left] = numbers[right];
                numbers[right] = temp;
                
                // Move the pointers
                left++;
                right--;
            }
        }
        
        System.out.println("Rearranged Array: " + Arrays.toString(numbers) + " 🚀");
    }
}