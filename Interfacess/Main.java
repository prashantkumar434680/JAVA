interface In1{
    
    void m1();
    void m2();
}

interface In2{
    void m3();
    void m4();
}

class A implements In1{
    public void m1(){
        System.out.println("This is In1 method 1");
    }
    public void m2(){
        System.out.println("This is method 2");
    }
    public void m3(){
        System.out.println("This is method 3");
    }
    public void m4(){
        System.out.println("This is method 4");
    }
}

public class Main {
    public static void main(String[] args) {
        A ob = new A();
        ob.m1();
        ob.m2();
        ob.m3();
        ob.m4();
    }
}
