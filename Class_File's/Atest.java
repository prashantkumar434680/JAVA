class A{
    int x,y;
    A(){
        System.out.println("A");
    }
    static void show1(){
        System.out.println(10);
    }
}

class C extends A{
    int x,y;
    // C(){
    //     System.out.println("C");
    // }
    static void show(){
        System.out.println(20);
    }
}

// class B extends  A{
//     int z;
//     B(){
//         System.out.println("B");
//     }
//     void show(){
//         System.out.println("Hello class B.");
//     }
// }

class Atest{

    public static void main(String []a){
    System.out.println("Calling from main class....");
    C ob = new C();
    // ob.x = 5;
    // ob.y = 21;
    ob.show();
    C ob2 = new C();
    ob = ob2;
    ob.show();
    // ob.z = 10; //this gives error because 
    }
}













// // Interface for class A
// interface IA {
//     void show();
// }

// // Interface for class C
// interface IC {
//     void show();
// }

// // Class A implementing IA
// class A implements IA {
//     int x, y;

//     A() {
//         System.out.println("A");
//     }

//     // @Override
//     public void show() {
//         System.out.println("Hello class A.");
//     }
// }

// // Class C implementing IC
// class C implements IC {
//     int x, y;

//     C() {
//         System.out.println("C");
//     }

//     // @Override
//     public void show() {
//         System.out.println("Hello class C.");
//     }
// }

// // Class B extending A and implementing IC
// class B extends A implements IC {
//     int z;

//     B() {
//         System.out.println("B");
//     }

//     // @Override
//     public void show() {
//         System.out.println("Hello class B.");
//     }
// }

// // Main class
// class Atest {
//     public static void main(String[] args) {
//         System.out.println("Calling from main class....");
//         B ob = new B();
//         ob.x = 5;
//         ob.y = 21;
//         ob.z = 10; // Now this works
//         ob.show();

//     }
// }