public class sem3w5q4 {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7, 4};
        if (arr.length == 0) {
            System.out.println("The array is empty.");
        } else {
            int min = arr[0]; // Initialize min to the first element
            int max = arr[0]; // Initialize max to the first element

            // Iterate through the array to find min and max
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            System.out.println("Maximum element in the array: " + max);
            System.out.println("Minimum element in the array: " + min);
        }
    }
}
