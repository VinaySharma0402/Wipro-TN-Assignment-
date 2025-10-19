import java.util.Arrays;

public class WithoutTen {
    public static void main(String[] args) {
        int[] originalArray = {1, 10, 10, 2};

        // Create a new array of the same size. It's automatically filled with 0s!
        int[] newArray = new int[originalArray.length];
        int newIndex = 0; // This is our pointer for the new array

        // Let's inspect every element of the original array
        for (int i = 0; i < originalArray.length; i++) {
            // If the number is NOT 10, we keep it!
            if (originalArray[i] != 10) {
                newArray[newIndex] = originalArray[i];
                newIndex++; // Move to the next spot in our new array
            }
        }

        System.out.println("Original Array: " + Arrays.toString(originalArray));
        System.out.println("Array without 10s: " + Arrays.toString(newArray) + " ✨");
    }
}