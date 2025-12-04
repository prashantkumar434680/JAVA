
package mypackage;
public class Person {
    String name;
    int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
        show();
    }
    
    public void show(){
        System.err.println("Here are the Details....");
        System.out.println("Name is: "+this.name);
        System.out.println(" Age is: "+this.age);
    }
    // @Override
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 25);
        p1.show(); 
    }
}
