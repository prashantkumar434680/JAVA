public class Alive extends Thread{
    public static int amount = 0;

    public static void main(String args[]){
        Alive t = new Alive();
        t.start();
        //wait for finish thread
        while(t.isAlive()){
            System.out.println("Waiting...");
        }

        //Update amount ND PRINT ITS VALUE
        System.out.println("Main: " + amount);
        amount++;
        System.out.println("Main: "+amount);
    }

    public void run(){
        amount++;
    }
}
