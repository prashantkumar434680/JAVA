import java.io.*;

class File_open {
    public static void main(String arg[]) throws IOException {
    try (FileOutputStream fout = new FileOutputStream("prashant.txt")) {
    String text = "This data written using FileOutputStream\n";
    fout.write(text.getBytes());
    
    String number = "40\n";
    fout.write(number.getBytes());
    
    String decimal = "99.99\n";
    fout.write(decimal.getBytes());
}
    }
}