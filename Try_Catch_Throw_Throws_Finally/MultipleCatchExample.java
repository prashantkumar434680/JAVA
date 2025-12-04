public class MultipleCatchExample{
    public static void main(String[] ar){
        try {
            int[] num = {1,2,3};
            System.out.println(num[5]); //ArrayIndexOutOfBoundsException
            int result = 10/0; // ArithmeticException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bound");
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by Zeros.");
        }
        catch(Exception e){
            System.out.println("Some other Exception Occured.");
        }
    }
}