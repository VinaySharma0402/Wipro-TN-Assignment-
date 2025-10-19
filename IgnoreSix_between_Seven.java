public class IgnoreSix_between_Seven {
    public static void main(String[] args) {
        int[] numbers = {10, 3, 6, 1, 2, 7, 9};
        
        int sum = 0;
        boolean ignoreSection = false;

        // Loop through every number in the array!
        for (int number : numbers) {
            // If we find a 6, start the ignore mode!
            if (number == 6) {
                ignoreSection = true;
            }

            // ONLY add the number if we are NOT in ignore mode.
            if (!ignoreSection) {
                sum += number;
            }

            // If we find a 7 WHILE in ignore mode, turn it off!
            if (ignoreSection && number == 7) {
                ignoreSection = false;
            }
        }

        System.out.println("The calculated sum is: " + sum + " 🎉");
    }
}
