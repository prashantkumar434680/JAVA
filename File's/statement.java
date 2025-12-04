public class statement {
    public static void main(String args[]){
        int x, y;

        x = 10;
        y = 20;

        if(x < y){
            System.out.println("X is less than y");
        }

        x = x*2;
        if(x==y)
        System.out.println("X is equal to y");

        x = x*2;

        if(x > y)
        System.out.println("X is greather than y");

        // this won't display anything

        if(x == y)
        System.out.println("You won't see this");
        else{
            System.out.println("Thank you you are right.");
        }
    }
}
