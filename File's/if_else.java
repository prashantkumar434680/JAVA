public class if_else {
    boolean dataAvailable;

    public void processDataWrapper() {
        if (dataAvailable) {
            ProcessData();
        } else {
            waitForMoreData();
        }
    }

    // Placeholder methods for ProcessData and waitForMoreData
    public void ProcessData() {
        // Logic to process data
        System.out.println("Processing data...");
    }

    public void waitForMoreData() {
        // Logic to wait for more data
        System.out.println("Waiting for more data...");
    }

    // Main method to demonstrate functionality
    public static void main(String[] args) {
        if_else obj = new if_else();

        // Simulating data availability
        obj.dataAvailable = true;
        obj.processDataWrapper();

        obj.dataAvailable = false;
        obj.processDataWrapper();
    }
}

