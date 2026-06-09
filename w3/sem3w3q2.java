import java.util.*;

public class sem3w3q2 {  
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
        System.out.println("Java program to find the largest number among the three numbers");
        System.out.print("enter the no a ");
        int a = sc.nextInt();
        System.out.print("enter the no b ");
        int b = sc.nextInt();
        System.out.print("enter the no c ");
        int c = sc.nextInt();
        if (a>b) {
            if (a>c) {
           System.out.println("a is greater");
            } else {
                 System.out.println("c is greater");
            }
        
    } else {
        if (b>c) {
            System.out.println("b is greater");
        } else {
            System.out.println("c is greater");
        }
    }
   } 
}

