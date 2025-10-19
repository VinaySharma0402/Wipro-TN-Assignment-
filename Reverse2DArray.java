public class Reverse2DArray {
    public static void main(String[] args) {
        // 1. Check if exactly 4 arguments are provided
        if (args.length != 4) {
            System.out.println("Please enter 4 integer numbers");
            return; // Exit the program
        }

        // 2. Create a 2x2 array and a counter for arguments
        int[][] matrix = new int[2][2];
        int argIndex = 0;

        // 3. Populate the array from command line arguments
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                matrix[i][j] = Integer.parseInt(args[argIndex]);
                argIndex++;
            }
        }

        // 4. Print the original array
        System.out.println("The given array is :");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }

        // 5. Print the reversed array
        System.out.println("The reverse of the array is :");
        // Loop backwards from the last row and column
        for (int i = 1; i >= 0; i--) {
            for (int j = 1; j >= 0; j--) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }
    }
}