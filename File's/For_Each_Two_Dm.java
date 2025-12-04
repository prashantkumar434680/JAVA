
import java.util.Scanner;

public class For_Each_Two_Dm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int nums[][] = new int[3][5];

        // give's some value's
        System.out.println("Enter some number here...");
        for(int i = 0;i<3;i++)
        {
            for(int j=0;j<5;j++)
            {
                nums[i][j] = scanner.nextInt();
            }
        }

        System.out.println("This is your array...");
        for(int x[]: nums)
        {
            for(int y: x){
                System.out.println("Value is: " + y);
                sum += y;
            }
        }
        System.out.println("Sum is: " + sum);
    }
}
