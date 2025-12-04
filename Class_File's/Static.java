class Static {
    static int a =10;
    static int b = 20;
    static void meth(int x){
        System.out.println("X is: " + x);
        System.out.println("A is: " + a);
        System.out.println("B is: " + b);
    }

    static {
        System.out.println("static block initialized.");
        b = a * 4;
    }
    public static void main(String[] args) {
        meth(42);
    }
}