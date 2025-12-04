class A {
    void showA(A o) {
        if (o instanceof B) {
            System.out.println("This is class C");
        } else if (o instanceof C) {
            System.out.println("This is class B");
        } else if (o instanceof A) {
            System.out.println("This is class A");
        }
    }
}

class B extends A {
    void showB() {
        System.out.println("This is: class B");
    }
}

class C extends A {
    void showC() {
        System.out.println("This is: class C");
    }
}

class Mult {
    public static void main(String[] args) {
        A ob1 = new C();
        B ob2 = new B();
        A ob3 = new A();

        ob1.showA(ob1); // This is class A
        ob2.showA(ob2); // This is class B
        ob3.showA(ob3); // This is class C
    }
}