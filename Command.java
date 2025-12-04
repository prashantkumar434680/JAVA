public class Command {
    public static void main(String[] args) {
        if(args.length != 1)
        {
            System.out.println("!Invalid. Please enter again.");
            return;
        }

        int n = Integer.parseInt(args[0]);

        for(int i=n;i>=0;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int k=0;k<2*(n-i);k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }

        for(int i=0;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int k=0;k<2*(n-i);k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
