class Product { 
    private int productId; 
    private String productName; 
    private double price; 
    private int quantity; 
 
    // Constructor 
    public Product(int productId, String productName, double price, int quantity) { 
        this.productId = productId; 
        this.productName = productName; 
        this.price = price; 
        this.quantity = quantity; 
    } 
 
    // Getters and Setters 
    public int getProductId() { 
        return productId; 
    } 
 
    public String getProductName() { 
        return productName; 
    } 
 
    public void setProductName(String productName) { 
        this.productName = productName; 
    } 
 
    public double getPrice() { 
        return price; 
    } 
 
    public void setPrice(double price) { 
        this.price = price; 
    } 
 
    public int getQuantity() { 
        return quantity; 
    } 
 
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
    } 
} 
 
// Customer class 
class Customer { 
    private int customerId; 
    private String customerName; 
    private String address; 
 
    // Constructor 
    public Customer(int customerId, String customerName, String address) { 
        this.customerId = customerId; 
        this.customerName = customerName; 
        this.address = address; 
    } 
 
    // Getters and Setters 
    public int getCustomerId() { 
        return customerId; 
    } 
 
    public String getCustomerName() { 
        return customerName; 
    } 
 
    public void setCustomerName(String customerName) { 
        this.customerName = customerName; 
    } 
 
    public String getAddress() { 
        return address; 
    } 
 
    public void setAddress(String address) { 
        this.address = address; 
    } 
} 
 
// Node class for linked list of products 
class ProductNode { 
    Product data; 
    ProductNode next; 
 
    // Constructor 
    public ProductNode(Product data) { 
        this.data = data; 
        this.next = null; 
    } 
} 
 
// Node class for linked list of customers 
class CustomerNode { 
    Customer data; 
    CustomerNode next; 
 
    // Constructor 
    public CustomerNode(Customer data) { 
        this.data = data; 
        this.next = null; 
    } 
} 
 
// Bill class 
class Bill { 
    private int billId; 
    private Customer customer; 
    private ProductNode productHead; 
    private double totalAmount; 
 
    // Constructor 
    public Bill(int billId, Customer customer) { 
        this.billId = billId; 
        this.customer = customer; 
        this.productHead = null; 
        this.totalAmount = 0.0; 
    } 
 
    // Add product to the bill 
    public void addProduct(Product product) { 
        ProductNode newNode = new ProductNode(product); 
        if (productHead == null) { 
            productHead = newNode; 
        } else { 
            ProductNode temp = productHead; 
            while (temp.next != null) { 
                temp = temp.next; 
            } 
            temp.next = newNode; 
        } 
        totalAmount += product.getPrice(); 
    } 
 
    // Getters 
    public int getBillId() { 
        return billId; 
    } 
 
    public Customer getCustomer() { 
        return customer; 
    } 
 
    public double getTotalAmount() { 
        return totalAmount; 
    } 
 
    // Display products in the bill 
    public void displayProducts() { 
        ProductNode temp = productHead; 
        while (temp != null) { 
            System.out.println("Product ID: " + temp.data.getProductId() + 
                    ", Name: " + temp.data.getProductName() + 
                    ", Price: " + temp.data.getPrice()); 
            temp = temp.next; 
        } 
    } 
} 
 
// Store class 
class Store { 
    private ProductNode productHead; 
    private CustomerNode customerHead; 
    private Bill[] bills; 
    private int billCount; 
 
    // Constructor 
    public Store() { 
        productHead = null; 
        customerHead = null; 
        bills = new Bill[100]; // Assuming a maximum of 100 bills 
        billCount = 0; 
    } 
 
    // Add product to the store 
    public void addProduct(Product product) { 
        ProductNode newNode = new ProductNode(product); 
        if (productHead == null) { 
            productHead = newNode; 
        } else { 
            ProductNode temp = productHead; 
            while (temp.next != null) { 
                temp = temp.next; 
            } 
            temp.next = newNode; 
        } 
    } 
 
    // Add customer to the store 
    public void addCustomer(Customer customer) { 
        CustomerNode newNode = new CustomerNode(customer); 
        if (customerHead == null) { 
            customerHead = newNode; 
        } else { 
            CustomerNode temp = customerHead; 
            while (temp.next != null) { 
                temp = temp.next; 
            } 
            temp.next = newNode; 
        } 
    } 
 
    // Generate a new bill 
    public void generateBill(int billId, int customerId, int[] productIds) { 
        // Find the customer 
        Customer customer = null; 
        CustomerNode tempCustomer = customerHead; 
        while (tempCustomer != null) { 
            if (tempCustomer.data.getCustomerId() == customerId) { 
                customer = tempCustomer.data; 
                break; 
            } 
            tempCustomer = tempCustomer.next; 
        } 
 
        if (customer == null) { 
            System.out.println("Customer not found!"); 
            return; 
        } 
 
        // Create a new bill 
        Bill bill = new Bill(billId, customer); 
 
        // Add products to the bill 
        ProductNode tempProduct = productHead; 
        for (int productId : productIds) { 
            while (tempProduct != null) { 
                if (tempProduct.data.getProductId() == productId) { 
                    bill.addProduct(tempProduct.data); 
                    break; 
                } 
                tempProduct = tempProduct.next; 
            } 
        } 
 
        // Add the bill to the store 
        bills[billCount++] = bill; 
    } 
 
    // Display all products 
    public void displayProducts() { 
        ProductNode temp = productHead; 
        while (temp != null) { 
            System.out.println("Product ID: " + temp.data.getProductId() + 
                    ", Name: " + temp.data.getProductName() + 
                    ", Price: " + temp.data.getPrice() + 
                    ", Quantity: " + temp.data.getQuantity()); 
            temp = temp.next; 
        } 
    } 
 
    // Display all customers 
    public void displayCustomers() { 
        CustomerNode temp = customerHead; 
        while (temp != null) { 
            System.out.println("Customer ID: " + temp.data.getCustomerId() + 
                    ", Name: " + temp.data.getCustomerName() + 
                    ", Address: " + temp.data.getAddress()); 
            temp = temp.next; 
        } 
    } 
 
    // Display all bills 
    public void displayBills() { 
        for (int i = 0; i < billCount; i++) { 
            System.out.println("Bill ID: " + bills[i].getBillId() + 
                    ", Customer: " + bills[i].getCustomer().getCustomerName() + 
                    ", Total Amount: " + bills[i].getTotalAmount()); 
            System.out.println("Products:"); 
            bills[i].displayProducts(); 
        } 
    } 
} 
 
// Main class 
public class StoreBillingSystem { 
    public static void main(String[] args) { 
        Store store = new Store(); 
 
        // Add products 
        store.addProduct(new Product(1, "Laptop", 1000.0, 10)); 
        store.addProduct(new Product(2, "Mouse", 20.0, 50)); 
 
        // Add customers 
        store.addCustomer(new Customer(1, "John Doe", "123 Main St")); 
        store.addCustomer(new Customer(2, "Jane Smith", "456 Elm St")); 
 
        // Generate a bill 
        store.generateBill(1, 1, new int[]{1, 2}); 
 
        // Display products, customers, and bills 
        System.out.println("Products:"); 
        store.displayProducts(); 
 
        System.out.println("\nCustomers:"); 
        store.displayCustomers(); 
 
        System.out.println("\nBills:"); 
        store.displayBills(); 
} 
}