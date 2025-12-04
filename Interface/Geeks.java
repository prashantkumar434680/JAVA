import java.io.*;

public class Geeks {
    public static void main(String[] args) {
        try {
            FileInputStream fi = new FileInputStream("prashant.txt");
            
            System.out.println("Channel: " + fi.getChannel());
            System.out.println("File descriptor is: " + fi.getFD());
            
            System.out.println("Number of remaining bytes: " + fi.available());
            fi.skip(4);
            
            System.out.println("File Contents:");
            
            int ch;
            while ((ch = fi.read()) != -1) {
                System.out.print((char)ch);  // Changed println to print for better readability
            }
            
            fi.close();  // Important to close the stream
        } catch (FileNotFoundException e) {
            System.out.println(
                "File not found: Ensure 'file1.txt' exists in the working directory.");
        } catch (IOException e) {
            System.out.println(
                "An error occurred while reading the file: " + e.getMessage());
        }
    }
}