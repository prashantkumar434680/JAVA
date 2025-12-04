class Emi{
    double amount;
    double rate;
    double years;

    public Emi(double amount,double rate, double years){
        this.amount = amount;
        this.rate = rate;
        this.years = years;
    }
    
    protected double power(double base, int exponent) {
        if (exponent == 0) return 1;
        return base * power(base, exponent - 1);
    }

    public void Calculate_Emi() {
        double monthlyRate = (rate / 12) / 100;  // Convert annual to monthly rate in decimal
        int months = (int)(years * 12);
        
        double factor = power(1 + monthlyRate, months);
        double emi = amount * monthlyRate * factor / (factor - 1);
        
        System.out.printf("EMI/month is: %.2f%n", emi);
    }
}

class HomeLoan extends Emi{
    String Home_Type;
    double repo_rate;

    public HomeLoan(double amount,double rate, double years,String Home_Type, double repo_rate) {
        super(amount,rate,years);
        this.repo_rate = repo_rate;
        this.Home_Type = Home_Type;
    }

    public void setAmount(double amount)
    {
        this.amount = amount;
    }
    public void setRate(double rate)
    {
        this.rate = rate;
    }
    public void setrepoRate(double repo_rate)
    {
        this.repo_rate = repo_rate;
    }
    public void setHomeType(String Home_Type)
    {
        this.Home_Type = Home_Type;
    }

    protected double power(double base, int exponent) {
        if (exponent == 0) return 1;
        return base * power(base, exponent - 1);
    }

    public void Calculate_Emi() {
        this.rate += this.repo_rate;
        double monthlyRate = (rate / 12) / 100;  // Convert annual to monthly rate in decimal
        int months = (int)(years * 12);
        
        double factor = power(1 + monthlyRate, months);
        double emi = amount * monthlyRate * factor / (factor - 1);
        
        System.out.printf("EMI/month is: %.2f%n", emi);
    }
    
}

class CarEmi extends Emi {
   String car_model;

    public CarEmi(double amount,double rate, double years,String car_model) {
        super(amount,rate,years);
        this.car_model = car_model;
    }

    public void setAmount(double amount)
    {
        this.amount = amount;
    }
    public void setRate(double rate)
    {
        this.rate = rate;
    }

    public void setCarModel(String model){
        this.car_model = model;
    }

    public void Calculate_Emi(){

        if(car_model.equals("Alto")){
            this.amount -= 10000;
            double monthlyRate = (rate / 12) / 100;  // Convert annual to monthly rate in decimal
            int months = (int)(years * 12);
        
            double factor = power(1 + monthlyRate, months);
            double emi = amount * monthlyRate * factor / (factor - 1);
        
            System.out.printf("EMI/month is: %.2f%n", emi);
        }
        else{
            double monthlyRate = (rate / 12) / 100;  // Convert annual to monthly rate in decimal
            int months = (int)(years * 12);
        
            double factor = power(1 + monthlyRate, months);
            double emi = amount * monthlyRate * factor / (factor - 1);
        
            System.out.printf("EMI/month is: %.2f%n", emi);
        }
        
    }
   
}
public class TestEmi {
    public static void main(String[] args) {
        Emi e1 = new Emi(1000, 3, 2);
        HomeLoan h1 = new HomeLoan(10000, 2, 2, "flate", 2);
        CarEmi e2 = new CarEmi(10000, 3, 2, "Alto");
        CarEmi e3 = new CarEmi(10000, 3, 2, "Swift");
        e1.Calculate_Emi();
        e2.Calculate_Emi();
        e3.Calculate_Emi();
        h1.Calculate_Emi();
    }
}
