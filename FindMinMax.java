public class FindMinMax {
    public static void main(String[] args) {
        int[] numbers = {25, 14, 56, 15, 36, 99, 77, 18, 29};

        // Assume the first element is both the smallest and largest
        int min = numbers[0];
        int max = numbers[0];

        // Loop through the rest of the array (starting from the second element)
        for (int i = 1; i < numbers.length; i++) {
            // If the current number is smaller than the current min, update min
            if (numbers[i] < min) {
                min = numbers[i];
            }
            // If the current number is larger than the current max, update max
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Minimum value in the array: " + min);
        System.out.println("Maximum value in the array: " + max);
    }
}