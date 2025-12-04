
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
public class Find_Prim {
    public static void main(String[] args) throws IOException{
        int arr[] = new int[10];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a number.");
        for (int i = 0; i < 10; i++) {
            arr[i] = scanner.nextInt();
        }

        for(int i = 0;i<arr.length;i++)
        {
            if(arr[i] % 2 == 0)
            {
              System.out.println("This is not primenumber " + arr[i]);
            }
            else {
                System.out.println("This is a primenumber " + arr[i]);
            }
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Your  name: ");
        String name = reader.readLine();
        System.out.println("Your name is: " + name);

        System.out.println("Enter your age: ");
        int age = Integer.parseInt(reader.readLine());
        System.out.println("Your age is: " + age);

        
    }
}
