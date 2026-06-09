import java.io.*;

public class Q4week13{
    public static void main(String[] args)  throws Exception {
          String fileName="C:\\Users\\ahmad\\OneDrive\\Desktop\\NEW LAB WORK 3RD ZARA\\ZZZ.txt";
        FileOutputStream fo=new FileOutputStream(fileName);
        String str = "Hello";
        fo.write(str.getBytes());
        fo.close();
        FileWriter f=new FileWriter(fileName,true);
        f.write("My Name is Zara Yo");
         f.append(" I study in bca.");
       
        f.close();
    }
    
}
