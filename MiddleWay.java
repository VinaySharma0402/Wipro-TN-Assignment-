import java.util.Arrays;

public class MiddleWay {
    public static void main(String[] args) {
        // Given two arrays of length 3
        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};

        // The middle element of a 3-element array is at index 1
        int middleA = a[1];
        int middleB = b[1];

        // Create a new array with these middle elements
        int[] middleArray = {middleA, middleB};

        System.out.println("The new array with middle elements is: " + Arrays.toString(middleArray));
    }
}