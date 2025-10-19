public class SumAndAverage {
    public static void main(String[] args) {
        // 1. Initialize an integer array
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        // 2. Loop through the array to calculate the sum
        for (int number : numbers) {
            sum += number;
        }

        // 3. Calculate the average
        // We cast sum to double to ensure the division results in a decimal value
        double average = (double) sum / numbers.length;

        // 4. Print the results
        System.out.println("The sum of the array elements is: " + sum);
        System.out.println("The average of the array elements is: " + average);
    }
}