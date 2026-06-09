// 2# Write a Java Program to Write into a file
import java.io.*;

 public class Q2week13 {
    public static void main(String[] args) throws Exception {
        FileWriter fw = new FileWriter("C:\\Users\\ahmad\\OneDrive\\Desktop\\TEXT.txt");
        BufferedWriter br = new BufferedWriter(fw);
        fw.write("Hello World \n Learn Java \n Be Employed!");
        fw.close();

    }
    

    
}
