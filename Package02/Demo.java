
// import p1.Protection;
// import p1.SamePackage;
package p1;

public class Demo {
    public static void main(String[] args) {
        Protection ob1 = new Protection();
        Derived ob2 = new Derived();
        SamePackage ob3 = new SamePackage();
    }
}

//  Demo package2 
package p2;

public class Demo {
    public static void main(String[] args) {
    Protection2 ob1 = new Protection2();
    Otherpackage ob2 = new Otherpackage();
    }
}
