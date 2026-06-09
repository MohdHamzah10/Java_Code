import java.util.Scanner;

public class sem3w4q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        
        double sum = 0.0; // Initialize the sum
        
        // Calculate the sum of the series
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }
        
        // Print the result
        System.out.println("Sum of the series 1 + 1/2 + 1/3 + ... + 1/" + n + " is: " + sum);
    
    }
}


    

