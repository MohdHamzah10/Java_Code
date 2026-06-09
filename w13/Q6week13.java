
import java.io.*;
public class Q6week13 {
    public static void main(String[] args) throws Exception{
        int count=0;
        BufferedWriter bw=new BufferedWriter(new FileWriter("Zara11.txt"));
        bw.write("My name is hamzzz");
        bw.newLine();
        bw.write("This is not good.");
        bw.newLine();
        bw.write("and I love my homophobic rizz.");
        bw.newLine();
        bw.close();
        FileReader fr=new FileReader("Zara11.txt");
        BufferedReader br=new BufferedReader(fr);
        String str;
        while((str=br.readLine())!=null){
            count =count+1;
            if(count%2!=0){
               System.out.println(str); 
                
           }
        }
        System.out.println(count);
}
}
