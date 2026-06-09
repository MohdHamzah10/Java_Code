import java.util.*;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String s){
        super(s);
    }
}
public class Main1 {

    public static void main(String[] args) {
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
        age = sc.nextInt();

        if (age < 18) {

            try {

                throw new InvalidAgeException("invalid to vote");


            } catch (InvalidAgeException ex) {
                System.out.println("caught");
                System.out.println(ex.getMessage());
            }
        }      else{
                    System.out.println("welcome to vote")    ;


            }
        }
    }
