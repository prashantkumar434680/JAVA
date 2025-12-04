import java.util.ArrayList;
import java.util.List;

// Product class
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

// Bill class
class Bill {
    private int billId;
    private Customer customer;
    private List<Product> products;
    private double totalAmount;

    // Constructor
    public Bill(int billId, Customer customer) {
        this.billId = billId;
        this.customer = customer;
        this.products = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    // Add product to bill
    public void addProduct(Product product) {
        products.add(product);
        totalAmount += product.getPrice();
    }

    // Getters
    public int getBillId() {
        return billId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}

// Store class
class Store {
    private List<Product> products;
    private List<Customer> customers;
    private List<Bill> bills;

    // Constructor
    public Store() {
        products = new ArrayList<>();
        customers = new ArrayList<>();
        bills = new ArrayList<>();
    }

    // Add product
    public void addProduct(Product product) {
        products.add(product);
    }

    // Update product price
    public void updateProductPrice(int productId, double newPrice) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                product.setPrice(newPrice);
                break;
            }
        }
    }

    // Update product quantity
    public void updateProductQuantity(int productId, int newQuantity) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                product.setQuantity(newQuantity);
                break;
            }
        }
    }

    // Add customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Update customer address
    public void updateCustomerAddress(int customerId, String newAddress) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                customer.setAddress(newAddress);
                break;
            }
        }
    }

    // Generate bill
    public void generateBill(int billId, int customerId, List<Integer> productIds) {
        Customer customer = null;
        for (Customer c : customers) {
            if (c.getCustomerId() == customerId) {
                customer = c;
                break;
            }
        }

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        Bill bill = new Bill(billId, customer);
        for (int productId : productIds) {
            for (Product product : products) {
                if (product.getProductId() == productId) {
                    bill.addProduct(product);
                    break;
                }
            }
        }

        bills.add(bill);
    }

    // Display all products
    public void displayProducts() {
        for (Product product : products) {
            System.out.println("Product ID: " + product.getProductId() +
                    ", Name: " + product.getProductName() +
                    ", Price: " + product.getPrice() +
                    ", Quantity: " + product.getQuantity());
        }
    }

    // Display all customers
    public void displayCustomers() {
        for (Customer customer : customers) {
            System.out.println("Customer ID: " + customer.getCustomerId() +
                    ", Name: " + customer.getCustomerName() +
                    ", Address: " + customer.getAddress());
        }
    }

    // Display all bills
    public void displayBills() {
        for (Bill bill : bills) {
            System.out.println("Bill ID: " + bill.getBillId() +
                    ", Customer: " + bill.getCustomer().getCustomerName() +
                    ", Total Amount: " + bill.getTotalAmount());
            System.out.println("Products:");
            for (Product product : bill.getProducts()) {
                System.out.println("  - " + product.getProductName() + ": $" + product.getPrice());
            }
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

        // Generate bill
        store.generateBill(1, 1, List.of(1, 2));

        // Display products, customers, and bills
        System.out.println("Products:");
        store.displayProducts();

        System.out.println("\nCustomers:");
        store.displayCustomers();

        System.out.println("\nBills:");
        store.displayBills();
    }
}