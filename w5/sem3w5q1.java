public class sem3w5q1 { 
    public static void main(String[] args) {
        System.out.println("Odd numbers from 1 to 99:");

        // Use a for loop to iterate from 1 to 99
        for (int i = 1; i <= 99; i++) {
            // Check if the current number is odd
            if (i % 2 != 0) {
                System.out.print( i +",");
            }
        }
    }
}
