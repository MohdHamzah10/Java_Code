//1# Write a Java Program to Create a new file
 
import java.io.*;

public class Q1newweek13 {
    public static void main(String[] args)  {
        try{
        FileOutputStream fos = new FileOutputStream("\\C:\\Users\\ahmad\\OneDrive\\Desktop\\NEW LAB WORK 3RD ZARA\\test.txt");
         String str = "Learn Java Programming";

         fos.write(str.getBytes());
        
         fos.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        // catch(FileNotFoundException e){
        //     System.out.println(e);
        // }
        // catch(IOException e){
        //     System.out.println(e);
        // }
     


    }
    
}
