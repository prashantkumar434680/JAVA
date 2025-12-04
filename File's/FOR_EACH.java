import java.util.Scanner;

public class FOR_EACH {
    public static void main(String[] args) {
        int sum = 0;
        Scanner scanner = new Scanner(System.in);
        int arr[] = new int[10];

        System.out.println("Enter array here: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

        for(int x: arr){
            System.out.println("Value is: " + x);
            sum += x;
        } 
        System.out.println("sum is: " + sum);
    }
}
