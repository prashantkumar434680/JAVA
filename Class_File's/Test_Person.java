class Complex {
    int real;
    int img;

    Complex(){
        // This is an default constructor
    }

    Complex(int real,int img)
    {
        this.real = real;
        this.img = img;
    }

    void show()
    {
        System.out.println(real + " " + img + "i");
    }

    // function for adding two complex number with four paremetr's
    void Addition(int real1 ,int img1,int real2,int img2)
    {
        int Real = real1+real2;
        int img = img1+img2;

        System.out.println("Addition of Complex number is: " + Real + " " + img + "i");
    }

    void Addition(Complex c1,Complex c2)
    {
        int Real = c1.real + c2.real;
        int img = c1.img + c2.img;

        System.out.println("Addition of Complex number is: " + Real + " " + img + "i");
    }

    void Addition(Complex c)
    {
        int Real = real + c.real;
        int Img = img + c.img;

        System.out.println("Addition of Complex number is: " + Real + " " + Img + "i");
    }
}

class Test_Complex{

    public static void main(String args[])
    {
        Complex c1 = new Complex();
        Complex c2 = new Complex();
        
        c1.Addition(10, 20, 30, 40);
    }
}