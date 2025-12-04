import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your String");
        String input = sc.nextLine();

        boolean isBinary = input.matches("[01]+");
        System.out.println("This is binary: "+isBinary);
    }
}
