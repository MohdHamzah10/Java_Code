import java.io.*;
import java.util.*;
public class Q5week13 {
    public static void main(String[] args)throws Exception {
        Scanner sc=new Scanner(System.in);
        int count=0;
        String fileName="C:\\Users\\ahmad\\OneDrive\\Desktop\\NEW LAB WORK 3RD ZARA\\characters.txt";
        File f=new File(fileName);
        f.createNewFile();
        
        System.out.println("Enter what you want to write in your file");
        String str=sc.nextLine();
        
        BufferedWriter bf=new BufferedWriter(new FileWriter(fileName));
        bf.write(str);
        bf.close();
        
        System.out.println("You have written: ");
         FileReader fr=new FileReader(fileName);
         while(fr.ready()){
             char s=(char)fr.read();
             System.out.print(s);
             if(s>='a'&&s<='z'||s>='A'&&s<='Z'){
                 count++;
             } 
         }
         System.out.println();
         System.out.println("Total number of characters in your file is: "+count);
    }
}


