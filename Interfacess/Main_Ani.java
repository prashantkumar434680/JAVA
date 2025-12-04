abstract class A{
    abstract void sound();
    void eat(){
        System.out.println("Animal eating food");
    }
}

abstract class B extends A{
    void sound(){
        System.out.println("This is methos of class B sound");
    }

    void eat(){
        System.out.println("class B is eating");
    }
}
class C extends A{
    public void sound(){
        System.out.println("This is Class C sound method");
    }
    void eat(){
        System.out.println("Class C is eating food");
    }
}
public class Main_Ani {
    public static void main(String[] args) {
        A ob1 = new B();
        A ob2 = new C();
        ob1.eat();
        ob1.sound();
        ob2.eat();
        ob2.sound();
    }
}
