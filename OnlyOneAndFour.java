public class OnlyOneAndFour {
    public static void main(String[] args) {
        int[] numbers = {1, 4, 1, 4};
        boolean isOnlyOneAndFour = true; // Let's be optimistic!

        // Inspect each number in the array
        for (int number : numbers) {
            // If we find a number that is NOT 1 AND NOT 4...
            if (number != 1 && number != 4) {
                isOnlyOneAndFour = false; // Our assumption was wrong!
                break; // No need to check the rest, we have our answer.
            }
        }

        System.out.println("Does the array only contain 1s and 4s? " + isOnlyOneAndFour);
    }
}