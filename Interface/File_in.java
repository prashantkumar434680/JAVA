import java.io.*;

class File_in {
    public static void main(String args[]) {
        try (
		    FileOutputStream fin = newFileInputStream("prashant.bin")) {
            System.out.println(fin.readUTF());
            System.out.println(fin.readInt());
            System.out.println(fin.readDouble());
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        }
    }
}