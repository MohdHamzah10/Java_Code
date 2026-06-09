public class sem3w5q3 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5}; // Initialize an array

        // Check if the array is empty or has only one element
        if (arr.length <= 1) {
            System.out.println("The array has no elements to swap.");
        } else {
            // Swap the first and last elements
            int temp = arr[0];
            arr[0] = arr[arr.length - 1];
            arr[arr.length - 1] = temp;

            // Print the modified array
            System.out.print("Array after swapping first and last elements: ");
            for (int element : arr) {
                System.out.print(element + " ");
            }
        }
    }
}
