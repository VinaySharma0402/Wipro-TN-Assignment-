public class PrimeNumberHunt {
    public static void main(String[] args) {
        System.out.println("Let's find all the prime numbers between 10 and 99!");

        // The outer loop picks the number to check
        for (int number = 10; number <= 99; number++) {
            boolean isPrime = true;

            // The inner loop checks if 'number' is prime
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false; // Found a factor
                    break;
                }
            }

            // If the isPrime flag is still true, we found one!
            if (isPrime) {
                System.out.print(number + " ");
            }
        }
        System.out.println("\n\nThat's all of them! 🎉");
    }
}