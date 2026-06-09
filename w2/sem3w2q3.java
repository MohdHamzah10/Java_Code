import java.util.*;//here we imported the scanner class

public class sem3w2q3 {
public static void main (String[] args){
    Scanner sc = new Scanner(System.in);//here we define the scanner class

    System.out.println("THIS IS CODE FOR CALCULATING THE CUBE OF THE NUMBER ");
    
    System.out.print("Enter the number: ");
    int num1 = sc.nextInt();
    
    int result = num1 * num1 * num1;
    
    System.out.println("The result of cube of the number " + num1 + "is"+ result);
     }
    
}


