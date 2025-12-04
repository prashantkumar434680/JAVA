public class Switch {
    public static void main(String args[])
    {
        for(int i = 0; i < 6; i++){
            switch(i){
                case 0 :
                System.out.println("i is zero");
                break;

                case 1 :
                System.out.println("i is one");
                break;

                case 2 :
                System.out.println("i is two");
                break;

                case 3 :
                System.out.println("i is three");
                break;

                default:
                System.out.println("I am default person.");
            }

            // long a = 5;

            
        }

        // int k,j;
            
        //     k = 100;
        //     j = 200;

        //     while(++k < --j);
        //     System.out.println("Middle is: " + k);

        int n=10;
        do { 
            System.out.println("tick " + n);
            --n;
        } while (n > 0);
    }
}
