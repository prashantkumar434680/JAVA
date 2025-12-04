package p2;

class Otherpackage {
    Otherpackage(){
        p1.Protection p = new p1.Protection();

        // class only(Private)
        // System.out.println("a"+p.a);

        // subclass only(Protected)
        // System.out.println("a"+p.a);

        // all(public)
        System.out.println("c"+p.c);
    }
}
