import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] numbers = {12, 34, 12, 45, 67, 89, 45};
        
        System.out.println("Original Array: " + Arrays.toString(numbers));

        // 1. Create a LinkedHashSet to maintain insertion order
        LinkedHashSet<Integer> uniqueNumbersSet = new LinkedHashSet<>();
        
        // 2. Add all elements from the array to the set
        for (int number : numbers) {
            uniqueNumbersSet.add(number);
        }

        // 3. The set now contains only unique elements
        System.out.println("Array with duplicates removed: " + uniqueNumbersSet);
    }
}