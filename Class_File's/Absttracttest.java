abstract class A{
    abstract void method1();
    abstract void method2();
}

abstract class B extends A{
    void method1(){
        System.err.println("Hello class B");
    }
    
}

class C extends A{
    void method2(){
        System.err.println("Hello class B");
    }
    void method1(){
        System.err.println("Hello class B");
    }
}
class Absttracttest{
    public static void main(String[] args) {
        C ob1 = new C();
        ob1.method1();
        ob1.method2();
    }
}