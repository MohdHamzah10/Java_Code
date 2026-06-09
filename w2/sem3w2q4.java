//Write a Java program that takes three numbers as input to calculate and print the average of the numbers.
import java.util.*;

public class sem3w2q4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("this is the code for calculating the avrage of 3 numbers ");
        System.out.print("enter the first number =");
        float a = sc.nextFloat();
        System.out.print("enter the second number =");
        float b = sc.nextFloat();
        System.out.print("enter the third number =");
        float c = sc.nextFloat();
        
        System.out.print("the average of the above 3 numbers is = "+((a+b+c)/3));
     

    }

    
}

