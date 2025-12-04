public class Zero{
    public static void main(String ar[]){
        try {
            int a = Integer.parseInt(ar[0]);
            int b = Integer.parseInt(ar[1]);
            int result = a/b;
            System.out.println("Result: "+result);
            System.out.println("Hello Coder Army.");
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divided by zero.");
            System.out.println(e);
        }
        finally{
            System.out.println("This code is going for executing.");
        }
        System.out.println("main section will start from here.");
    }
}