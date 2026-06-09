import java.util.Scanner;

public class sem3w4q1 {
 public static void main(String[] args) {
  // Create an array to store the values
  int[] numbers = new int[10];

  // Insert values 10, 20, 30, and so on into the array
  for (int i = 0; i < numbers.length; i++) {
      numbers[i] = (i + 1) * 10;
  }

  // Display the elements of the array
  System.out.println("Elements in the array:");
  for (int i = 0; i < numbers.length; i++) {
      System.out.println(numbers[i]);
        }
    }
}
