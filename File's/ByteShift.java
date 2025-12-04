public class ByteShift {
    public static void main(String args[])
    {
        byte a = 64, b;
        int i;

        i = a << 2;
        b = (byte) (a << 2);

        System.out.println("Original value of a is: " + a);
        System.out.println("Original value of b and i is: " + b + " " + i);


        int num = 0xFFFFFFE;

        for(int i1 =0;i1<4;i1++)
        {
            num = num << 1;
            System.out.println(num);
        }
    }
}
