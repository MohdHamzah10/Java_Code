import java.util.*;

public class sem3w3q4 {
    public static void main(String[] args){
       Scanner sc= new Scanner(System.in);
       
       System.out.print("Enter a number: ");
       int number = sc.nextInt();

       while (number >= 10) {
           number = number / 2;
           System.out.println("Result after division by 2: " + number);
       }

       System.out.println("Number is now less than 10.");

       }
    }
    
