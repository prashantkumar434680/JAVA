import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import pro.Expense;
import pro.ExpenseStorage;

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
