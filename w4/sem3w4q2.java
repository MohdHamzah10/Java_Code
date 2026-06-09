public class sem3w4q2 {
    public static void main(String[] args) {
        // Define an array of integers
        int[] numbers = { 5, 10, 15, 20, 25 };

        // Initialize a variable to store the sum
        int sum = 0;

        // Iterate through the array and add each element to the sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Print the sum
        System.out.println("Sum of array elements: " + sum);
    }
}
