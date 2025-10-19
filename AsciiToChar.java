public class AsciiToChar {
    public static void main(String[] args) {
        // ASCII values for J, A, V, A
        int[] asciiValues = {74, 65, 86, 65};

        System.out.print("The corresponding characters are: ");
        // Loop through each ASCII value
        for (int value : asciiValues) {
            // Cast the integer to a char to get the character
            System.out.print((char) value);
        }
        System.out.println(); // For a new line at the end
    }
}