import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;




public class Expense {
    private String date;
    private String description;
    private double amount;

    public Expense(String date, String description, double amount) {
        this.date = date;
        this.description = description;
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String toString() {
        return String.format("Date: %s | Description: %-20s | Amount: $%.2f", date, description, amount);
    }
}


public class ExpenseStorage {
    private static String fileName = "expenses.txt";
    private static double monthlyLimit = 1000.00;

    public static void saveExpenses(ArrayList<Expense> expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Expense e : expenses) {
                writer.println(e.getDate() + "," + e.getDescription() + "," + e.getAmount());
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    public static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    expenses.add(new Expense(parts[0], parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }

    public static double getMonthlyLimit() {
        return monthlyLimit;
    }

    public static void setMonthlyLimit(double limit) {
        monthlyLimit = limit;
    }
}

 
 
public class ExpenseTracker {
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        ArrayList<Expense> expenses = ExpenseStorage.loadExpenses();
        double monthlyLimit = ExpenseStorage.getMonthlyLimit();

        while (true) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addExpense(expenses, monthlyLimit);
                    break;
                case 2:
                    viewAllExpenses(expenses);
                    break;
                case 3:
                    viewMonthlyExpenses(expenses);
                    break;
                case 4:
                    viewYearlyExpenses(expenses);
                    break;
                case 5:
                    setMonthlyLimit();
                    monthlyLimit = ExpenseStorage.getMonthlyLimit();
                    break;
                case 6:
                    showBasicChart(expenses);
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
