package p1;
public class Protection {
    int n=1;
    private int a = 2;
    protected int b = 3;
    public int c = 4;
    public Protection(){
        System.out.println("base constructor");
        System.out.println("n" + n);
        System.out.println("a" + a);
        System.out.println("b" + b);
        System.out.println("c" + c);
    }
}