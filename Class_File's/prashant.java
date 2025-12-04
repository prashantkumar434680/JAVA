class A{
    void showA(A o)
    {
        System.out.println(o.getClass());
    }
}

class B extends A{
    void showB(){
        System.out.println("This is: class B");
    }
}

class C extends A{
    void showC(){
        System.out.println("This is: class c");
    }
}

class Mult{
    public static void main(String[] args) {
      A ob1 = new C();
      B ob2 = new B();
      C  ob3 = new C();
      ob1 = ob2;
      ob1.showA(ob1);
      ob2.showA(ob2);
      ob3.showA(ob3);
    }
}