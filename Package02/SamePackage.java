package p1;

public class SamePackage {
    SamePackage(){
        Protection p = new Protection();
        System.out.println("same packages constructor");
        System.out.println("n" + p.n);
        System.out.println("b" + p.b);
        System.out.println("c" + p.c);
    }
}
