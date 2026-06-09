import java.util.*;

public class sem3w3q3 {
    public static void main(String[] args){
       Scanner sc= new Scanner(System.in);
          System.out.println("Java program that takes a number as input and prints its\n" + //
                  "multiplication table upto 10.");

       System.out.print("Enter a number: ");
       int number = sc.nextInt();
       
       System.out.println("Multiplication table for " + number + ":");
       
       for (int i = 1; i <= 10; i++) {
           int result = number * i;
           System.out.println(number + " x " + i + " = " + result);
       }
    }
    
}
