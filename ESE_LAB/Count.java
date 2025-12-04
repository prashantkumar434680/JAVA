import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        String[] str = input.split("\\s+");
        System.out.println("Count is: "+str.length);
    }
}
