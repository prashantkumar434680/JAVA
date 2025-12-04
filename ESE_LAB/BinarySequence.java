import java.util.*;
public class BinarySequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        boolean isBinary = input.matches("[01]+");
        System.out.println("this contain: "+isBinary);
    }
}
