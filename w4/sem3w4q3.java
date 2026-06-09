public class sem3w4q3 {
    public static void main(String[] args) {
        int n = 5; // Number of rows in the pattern
        
        // Outer loop for each row
        for (int i = 1; i <= n; i++) {
            
            // Inner loop to print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  "); // Print two spaces for formatting
            }
            
            // Inner loop to print the first half of the pattern
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            
            // Inner loop to print the second half of the pattern
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            
            // Move to the next line after each row
            System.out.println();
        }
    }
}
