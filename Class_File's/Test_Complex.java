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
        System.out.println(real + "+" + img + "i");
    }

    // function for adding two complex number with four paremetr's
    Complex Addition(int real1 ,int img1,int real2,int img2)
    {
        int Real = real1+real2;
        int img = img1+img2;

        return new Complex(Real,img);
        // System.out.println("Addition of Complex number is: " + Real + "+" + img + "i");
    }

    Complex Addition(Complex c1,Complex c2)
    {
        int Real = c1.real + c2.real;
        int img = c1.img + c2.img;

        return new Complex(Real,img);  
        // System.out.println("Addition of Complex number is: " + Real + "+" + img + "i");
    }

    Complex Addition(Complex c)
    {
        int Real = real + c.real;
        int Img = img + c.img;

        return new Complex(Real,img);
        // System.out.println("Addition of Complex number is: " + Real + "+" + Img + "i");
    }
}

class Test_Complex{

    public static void main(String args[])
    {
        Complex c1 = new Complex();
        Complex c2 = new Complex();
        
        Complex result1 = c1.Addition(10, 20, 30, 40);
        System.out.print("Result of addition (real & imaginary parts): ");
        result1.show();

        Complex c3 = new Complex(10,20);
        Complex c4 = new Complex(90,50);

        Complex result2 = c3.Addition(c4);
        System.out.print("Result of addition (one Complex object with calling object): ");
        result2.show();

        Complex c5 = new Complex(1,5);
        Complex c6 = new Complex(5,9);

        Complex result3 = c5.Addition(c5, c6);
        System.out.print("Result of addition (two Complex objects): ");
        result3.show();
    }
}