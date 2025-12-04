import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Expense{
    private String category;
    private String date;
    private String description;
    private double amount;

    public Expense(String category,String date,String description,double amount){
        this.category = category;
        this.date = date;
        this.amount = amount;
        this.description = description;
    }

    public String getCategory(){
        return category;
    }

    public double getAmount(){
        return amount;
    }

    public String getDescription(){
        return description;
    }


    public String getDate(){
        return date;
    }

    public String toString(){
        return String.format("%s %.2f %s %s",category,amount,date,description);
    }

    public static Expense fromString(String str) {
        String[] parts = str.split("\\|");
        return new Expense(parts[0], Double.parseDouble(parts[1]), parts[2], parts[3]);
    }
}


class User{
    private String username;
    private String password;
    private ArrayList<Expense>expenses;
    private ArrayList<String>budgetCategories;
    private ArrayList<Double>budgetLimits;

    public User(String userName, String password){
        this.username = username;
        this.password = password;
        this.expenses = new ArrayList<>();
        this.budgetCategories = new ArrayList<>();
        this.budgetLimits = new ArrayList<>();
    }  

    public void saveToFile(PrintWriter writer){
        writer.println(username+","+password);

        writer.println("[BUDGETS]");
        for(int i=0;i<budgetCategories.size();i++){
            writer.println(budgetCategories.get(i)+":"+budgetLimits.get(i));
        }

        writer.println("[Expenses]");
        for(Expense expense : expenses){
            writer.println(expense.toString());  
        }
        writer.println("[END_USER]");
    }
}


public static User loadFromFile(BufferedReader reader) throws IOException{
        String username = "";
        String password = "";
        ArrayList<Expense> expenses = new ArrayList<>();
        ArrayList<String> categories = new ArrayList<>();
        ArrayList<Double> limits = new ArrayList<>();

        // Read user info
        String line = reader.readLine();
        if (line != null) {
            String[] parts = line.split(",");
            username = parts[0];
            password = parts[1];
        }
        
        User user = new User(username, password);
        
        // Read budgets
        line = reader.readLine(); // Skip [BUDGETS] marker
        while ((line = reader.readLine()) != null && !line.equals("[EXPENSES]")) {
            String[] budgetParts = line.split(":");
            user.setBudgetLimit(budgetParts[0], Double.parseDouble(budgetParts[1]));
        }
        
        // Read expenses
        while ((line = reader.readLine()) != null && !line.equals("[END_USER]")) {
            user.addExpense(Expense.fromString(line));
        }
        
        return user;
}

public class ExpensesTracker {
    
}
