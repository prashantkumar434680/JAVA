public class Exc2 {
    public static void main(String[] args) {
        int d,a;
        try {
            d = 0;
            a = 42/d;
            System.out.println("This willn't be printed.\n");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero.");
        }
        System.out.println("After catch statement.\n");
    }
}
