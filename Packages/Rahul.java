package mypacktwo;

class Balance {
    String name;
    double bal;
    Balance(String name, double bal)
    {
        this.name = name;
        this.bal = bal;
    }

    void show(){
        if(bal < 0)
        {
            System.out.println("-->");
        }
        System.out.println(name + ": $" + bal);
    }
}

public class Rahul {
    public static void main(String[] args) {
        Balance b[] = new Balance[3];
        b[0] = new Balance("Prashant", 200000);
        b[1] = new Balance("Rahul", 100000);
        b[2] = new Balance("Dharana", 200000);

        for(int i=0;i<3;i++)
        {
            b[i].show();
        }
    }
}