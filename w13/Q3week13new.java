import java.io.*;

public class Q3week13new {
    public static void main(String[] args) throws Exception{
        FileReader fr = new FileReader("C:\\Users\\hamzah\\OneDrive\\Desktop\\file11.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = new FileWriter("C:\\Users\\hamzah\\OneDrive\\Desktop\\Fl.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        
        String line;

        while ((line = br.readLine()) != null) {
            // Read each line from file11.txt and write it to File11.txt
            bw.write(line);
            bw.newLine(); // Add a new line for each line read
        }

        // Close the resources
        br.close();
        fr.close();
        bw.close();
        fw.close();
    }
}

