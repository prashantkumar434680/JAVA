public class Break_goto {
    public static void main(String[] args) {
        // boolean t = true;

        // first:{
        //     second:{
        //         third:{
        //             System.out.println("Before the break.");
        //             if(t) break second;
        //             System.out.println("This will'not execute.");
        //         }
        //         System.out.println("This will'not execute.");
        //     }
        //     System.out.println("This will execute after second block.");
        // }


        outer: for(int i=0;i<3;i++)
        {
            System.out.println("Pass " + i + ": ");
            for(int j =0;j<100;j++)
            {
                if(j == 10)
                break outer;
                System.out.println(j + " ");
            }
            System.out.println("This will'not execute.");
        }
        System.out.println("Loop's complete.");
    }
}
