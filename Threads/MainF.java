

class Counter {
    private static int staticCount = 0;
    private static int instanceCount = 0;

    public static synchronized void incrementStatic(){
        staticCount++;
    }
    public static synchronized void incrementInstance(){
        instanceCount++;
    }

    public static int getStaticCount(){
        return staticCount;
    }

    public int getInstanceCount(){
        return instanceCount;
    }
}

public class MainF {
    public static void main(String[] args) throws Exception {
        Counter c = new Counter();
        
        Thread t1 = new Thread(() ->{
            for(int i=0;i<1000;i++)
            c.incrementStatic();
        });
        
        Thread t2 = new Thread(() -> {
            for(int i=0;i<1000;i++)
            c.incrementInstance();
        });
        
        t1.start();
        t2.start();
        
        // t1.join();
        // t2.join();
        
        System.out.println("Count: " + c.getInstanceCount()); // May not be 1000
        System.out.println("Count: " + c.getInstanceCount()); // May not be 1000
    }
}
