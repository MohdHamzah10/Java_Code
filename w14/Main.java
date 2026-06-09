import java.util.*;
public class Main {
    public static void main(String[] args) {
        int a,b;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number a:");
        a=sc.nextInt();
      System.out.println("enter a number b:");
      b=sc.nextInt();
      if(b==0) {
          try {
              System.out.println(a / b);
          } catch (ArithmeticException e) {
              System.out.println("devided by zero operation not possible");
          }
      }
      else{
          System.out.println("result" +(a/b));
          }
      }




    }
