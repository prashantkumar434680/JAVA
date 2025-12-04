
public class d0_while_loop {
    public static void main(String[] args)
        throws java.io.IOException {
            char choice;
            
            do{
                System.out.println("Help on: ");

                System.out.println("Choose one: ");
                choice = (char) System.in.read();
            }

            while(choice < '1' || choice > '5');

            System.out.println("\n");

            switch(choice){
                case '1':
                System.out.println("Hello Prashant");
                break;

                case '2':
                System.out.println("Hello Rahul");
                break;
                
                case '3':
                System.out.println("Hello Dharana");
                break;

                default:
                System.out.println("Hello Dheeraj");
            }
        }
}
