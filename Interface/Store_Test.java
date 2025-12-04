
class Customer {
    String name;
    int customerId;
    String address;
    String phone;
    String membershipInfo;
    PaymentMethod paymentMethods;

    Customer(String name,int customerId,String address,String phone,String membershipInfo){
        this.name = name;
        this.customerId = customerId;
        this.address = address;
        this.phone = phone;
        this.membershipInfo = membershipInfo;
    }

    void addPaymentMethods(PaymentMethod method){
        this.paymentMethods = method;
    }

    void dispalyInfo(){
        System.out.println("Name:" + name);
        System.out.println("Phone:" + phone);
        System.out.println("CustomerId:" + customerId);
        System.out.println("membershipInfo:" + membershipInfo);
        System.out.println("Payment Method:" + paymentMethods);
        System.out.println("============================================");
    } 
}

interface PaymentMethod{
    void payment(double amount);
    void deposit(double amount);
}
class CreditCard implements PaymentMethod
{
    String cardNumber;

    CreditCard(String cardNumber){
        this.cardNumber = cardNumber;
    }
    public void payment(double amount){
        System.out.println("Payment through Credit Card." + amount);
    }

    public void deposit(double amount){
        System.out.println("Payment through Debit Card." + amount);
    }

}

class DebitCard implements PaymentMethod
{
    String cardNumber;

    DebitCard(String cardNumber){
        this.cardNumber = cardNumber;
    }
    public void payment(double amount){
        System.out.println("Payment through Credit Card." + amount);
    }

    public void deposit(double amount){
        System.out.println("Payment through Debit Card." + amount);
    }

}


class Store {

    Store(){
        this.customers = new ArrayList<>();
    }

    void addCustomer(Customer customer){
        customers.add(customer);
    }

    void displayCustomers(){
        for(Customer customer:customers){
            customer.dispalyInfo();
        }
    }
}
public class Store_Test {
    public static void main(String[] args) {
        Store store = new Store();
        Customer c1 = new Customer("Rahul",1,"Delhi","1234567890","Gold");
        CreditCard cc1 = new CreditCard("1234567");
        c1.addPaymentMethods(cc1);
        System.out.println("============================================");
        cc1.payment(2000);
        store.addCustomer(c1);

        Customer c2 = new Customer("Prashant",2,"Jaipur","1234567890","Gold");
        DebitCard dc1 = new DebitCard("9876543");
        c2.addPaymentMethods(dc1);
        dc1.deposit(5000);
        store.addCustomer(c2);

        Customer c3 = new Customer("Balram",3,"Jaipur","1234567890","Gold");
        DebitCard dc2 = new DebitCard("9876543");
        c3.addPaymentMethods(dc2);
        dc2.payment(30000);
        store.addCustomer(c3);

        store.displayCustomers();
    }
}
