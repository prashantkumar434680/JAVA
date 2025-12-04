import java.io.*;

public class TryWithResourcesExample{
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("prashant.txt"))) {
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("IOException occurred: " + e.getMessage());
        }
    }
}