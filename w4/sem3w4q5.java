import java.util.Scanner;

public class sem3w4q5 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();
        
        int sum = 0; // Initialize the sum
        
        // Compute the sum of digits
        while (number != 0) {
            int digit = number % 10; // Get the last digit
            sum += digit; // Add the digit to the sum
            number /= 10; // Remove the last digit
        }
        
        // Print the result
        System.out.println("Sum of the digits: " + sum);
    }
}
