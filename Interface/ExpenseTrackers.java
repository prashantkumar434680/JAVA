import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Expense implements Serializable {
    private static final long serialVersionUID = 1L;
    private String category;
    private double amount;
    private String date;
    private String description;

    public Expense(String category, double amount, String date, String description) {
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getCategory() { 
	    return category; 
	}
    public double getAmount() { 
	    return amount; 
	}
    public String getDate() {
		return date;
	}
    public String getDescription() {
		return description;
	}

    public String toString() {
        return String.format("Category: %-15s Amount: %-10.2f Date: %-12s Description: %s",
                category, amount, date, description);
    }
}

class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
    private ArrayList<Expense> expenses;
    private ArrayList<String> budgetCategories;
    private ArrayList<Double> budgetLimits;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.expenses = new ArrayList<>();
        this.budgetCategories = new ArrayList<>();
        this.budgetLimits = new ArrayList<>();
    }

    public String getUsername() {
		return username;
	}

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        checkBudget(expense.getCategory());
    }

    private void checkBudget(String category) {
        for (int i = 0; i < budgetCategories.size(); i++) {
            if (budgetCategories.get(i).equals(category)) {
                double total = 0;
                for (Expense e : expenses) {
                    if (e.getCategory().equals(category)) {
                        total += e.getAmount();
                    }
                }
                if (total > budgetLimits.get(i)) {
                    System.out.println("\nWARNING: Budget exceeded for category '" + category + "'");
                }
            }
        }
    }

    public void setBudgetLimit(String category, double limit) {
        int index = budgetCategories.indexOf(category);
        if (index != -1) {
            budgetLimits.set(index, limit);
        } else {
            budgetCategories.add(category);
            budgetLimits.add(limit);
        }
    }

    public void displayExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses recorded yet.");
            return;
        }
        
        System.out.println("\nYour Expenses:");
        System.out.println("------------------------------------------------------------------");
        System.out.printf("%-15s %-12s %-12s %s\n", "Category", "Amount", "Date", "Description");
        System.out.println("------------------------------------------------------------------");
        for (Expense e : expenses) {
            System.out.printf("%-15s %-12.2f %-12s %s\n", 
                    e.getCategory(), e.getAmount(), e.getDate(), e.getDescription());
        }
        System.out.println("------------------------------------------------------------------");
    }

    public void displayMonthlyReport(String month, String year) {
        String searchPattern = "/" + month + "/" + year;
        double total = 0;
        
        for (Expense e : expenses) {
            if (e.getDate().contains(searchPattern)) {
                total += e.getAmount();
            }
        }
        
        System.out.printf("\nMonthly Report for %s/%s: Total Expenses = %.2f\n", month, year, total);
    }

    public void displayYearlyReport(String year) {
        String searchPattern = "/" + year;
        double total = 0;
        
        for (Expense e : expenses) {
            if (e.getDate().endsWith(searchPattern)) {
                total += e.getAmount();
            }
        }
        
        System.out.printf("\nYearly Report for %s: Total Expenses = %.2f\n", year, total);
    }
}

public class ExpenseTrackers {
    private static final String DATA_FILE = "expense_tracker_data.ser";
    private static ArrayList<User> users = new ArrayList<>();
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();
        
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                users = (ArrayList<User>) ois.readObject();
                System.out.println("Data loaded successfully.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error loading data: " + e.getMessage());
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n===== Expense Tracker =====");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.exit(0);
            default:
                System.out.println("Invalid choice. Try again.");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n===== Main Menu =====");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Set Budget Limit");
        System.out.println("4. Monthly Report");
        System.out.println("5. Yearly Report");
        System.out.println("6. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                addExpense();
                break;
            case 2:
                currentUser.displayExpenses();
                break;
            case 3:
                setBudgetLimit();
                break;
            case 4:
                monthlyReport();
                break;
            case 5:
                yearlyReport();
                break;
            case 6:
                currentUser = null;
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }
    }

    private static void login() {
        System.out.print("\nUsername: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.authenticate(password)) {
                currentUser = user;
                System.out.println("\nLogin successful! Welcome, " + username + "!");
                return;
            }
        }
        System.out.println("\nInvalid username or password.");
    }

    private static void register() {
        System.out.print("\nChoose a username: ");
        String username = scanner.nextLine();
        
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        System.out.print("Choose a password: ");
        String password = scanner.nextLine();

        User newUser = new User(username, password);
        users.add(newUser);
        saveData();
        System.out.println("\nRegistration successful! Please login.");
    }

    private static void addExpense() {
        System.out.println("\n=== Add New Expense ===");
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        System.out.print("Date (DD/MM/YYYY): ");
        String date = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();

        currentUser.addExpense(new Expense(category, amount, date, description));
        saveData();
        System.out.println("\nExpense added successfully!");
    }

    private static void setBudgetLimit() {
        System.out.println("\n=== Set Budget Limit ===");
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Budget Limit: ");
        double limit = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        currentUser.setBudgetLimit(category, limit);
        saveData();
        System.out.println("\nBudget limit set for '" + category + "'");
    }

    private static void monthlyReport() {
        System.out.println("\n=== Monthly Report ===");
        System.out.print("Month (MM): ");
        String month = scanner.nextLine();
        System.out.print("Year (YYYY): ");
        String year = scanner.nextLine();

        currentUser.displayMonthlyReport(month, year);
    }

    private static void yearlyReport() {
        System.out.println("\n=== Yearly Report ===");
        System.out.print("Year (YYYY): ");
        String year = scanner.nextLine();

        currentUser.displayYearlyReport(year);
    }
}