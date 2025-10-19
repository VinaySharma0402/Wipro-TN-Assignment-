public class SearchArray {
    public static void main(String[] args) {
        int[] numbers = {1, 4, 34, 56, 7};
        int searchElement = 56;
        int index = -1; // Default value if not found

        // Loop through the array
        for (int i = 0; i < numbers.length; i++) {
            // Check if the current element matches the search element
            if (numbers[i] == searchElement) {
                index = i; // If found, store the index
                break;     // Exit the loop since we found it
            }
        }

        System.out.println("Searching for: " + searchElement);
        System.out.println("Index: " + index);
    }
}