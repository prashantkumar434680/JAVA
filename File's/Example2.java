public class Example2 {
    public static void main(String args[]){
        int num; //this declare's a variable called num

        num = 100;

        System.out.println("This is num: "+num);

        // num = num*2;
        System.out.println("The value of num * 2 is: "+num);

        if (num <= 100)
        {
            System.out.println("Square of "+num +" is: "+num*num);
            System.out.println("Thank you for executing.");
        }
        else {
            System.out.println(num+" is not <="+100);
            System.out.println("Okay bay.");
        }
    }
}
