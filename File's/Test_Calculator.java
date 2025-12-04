import java.util.Scanner;
class Calculator{

    int AddIntegers(int a,int b)
    {
        return a+b;
    }

    double AddRealNumber(double a,double b)
    {
        return a+b;
    }

}    

class Test_Calculator{
    public static void main(String[] args) {

        Calculator c = new Calculator();
        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Enter the two Integer Number here...");
        int i1 = scanner.nextInt();
        int i2 = scanner.nextInt();
    
        int result = c.AddIntegers(i1,i2);
        System.out.println("Result of adding two integers: " + result);


        System.out.println("Enter the two RealNumber here...");
        double d1 = scanner.nextDouble();
        double d2 = scanner.nextDouble();
    
        double Result = c.AddRealNumber(d2, d2);
        System.out.println("Result of adding two RealNumber: " + Result);
        }      

}
    