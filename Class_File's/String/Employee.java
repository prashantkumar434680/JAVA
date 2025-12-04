package mypackemp;
import mypackage.Person;
public class Employee extends Person{
    int salary;
    String department;

    Employee(String name,int age,int salary,String department){
       super(name,age);
       this.salary = salary;
       this.department = department;
    }

    void display(){
        // System.out.println("Here is the Employees details...");
        System.out.println("Salary is: "+this.salary);
        System.out.println("Department is: "+this.department);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", 20, 200000, "Product");
        e1.display();
    }
}
