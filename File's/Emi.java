
class Emi {
    int Principleamount;
    int rate;
    int year;

    void setvalues(int Principleamount, int rate) {
        this.Principleamount = Principleamount;
        this.rate = rate;
    }

    double Amount_of_Emi(int year) {
        double r = rate / 1200.0; // Monthly interest rate
        double month = year * 12; // Loan tenure in months
        double calc = Math.pow(1 + r, month);
        double EMI = (Principleamount * r * calc) / (calc - 1); // Correct EMI formula

        return EMI;
    }
}

class Home_Loan extends Emi {
    int repo_rate;
    String Home;

    void setvalues(int Principleamount, int rate, int repo_rate, String Home) {
        super.setvalues(Principleamount, rate);
        this.repo_rate = repo_rate;
        this.Home = Home;
    }

    double Amount_of_Emi(int year) {
        double effectiveRate = rate + repo_rate; // Effective interest rate
        double r = effectiveRate / 1200.0; // Monthly interest rate
        double month = year * 12; // Loan tenure in months
        double calc = Math.pow(1 + r, month);
        double EMI = (Principleamount * r * calc) / (calc - 1); // Correct EMI formula

        return EMI;
    }
}

class Car_Loan extends Emi {
    String model;

    void setvalues(int Principleamount, int rate, String model) {
        super.setvalues(Principleamount, rate);
        this.model = model;
    }

    double Amount_of_Emi(int year) {
        double r = rate / 1200.0; // Monthly interest rate
        double month = year * 12; // Loan tenure in months
        double calc = Math.pow(1 + r, month);
        double EMI = (Principleamount * r * calc) / (calc - 1); // Correct EMI formula

        if (model.equals("Alto")) {
            EMI -= 10000; // Discount for Alto model
        }
        return EMI;
    }
}

class Emi_Test {
    public static void main(String[] args) {
        System.out.println("Emi for personal loan....");
        Emi ob1 = new Emi();
        ob1.setvalues(100000, 10);
        System.out.println(ob1.Amount_of_Emi(5));

        System.out.println("Emi for Home_Loan....");
        Home_Loan ob2 = new Home_Loan();
        ob2.setvalues(123000, 12, 3, "flat");
        System.out.println(ob2.Amount_of_Emi(8));

        System.out.println("Emi for Car_Loan for Swift Car....");
        Car_Loan ob3 = new Car_Loan();
        ob3.setvalues(780000, 9, "Swift");
        System.out.println(ob3.Amount_of_Emi(7));

        System.out.println("Emi for Car_Loan for Alto Car....");
        Car_Loan ob4 = new Car_Loan();
        ob4.setvalues(780000, 9, "Alto");
        System.out.println(ob4.Amount_of_Emi(3));
    }
}