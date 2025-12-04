import java.io.*;
import java.util.Scanner;

class ExpenseNode {
    Expense data;
    ExpenseNode next;

    public ExpenseNode(Expense data) {
        this.data = data;
        this.next = null;
    }
}

class ExpenseList {
    private ExpenseNode head;
    private int size;

    public ExpenseList() {
        head = null;
        size = 0;
    }

    public void add(Expense expense) {
        ExpenseNode newNode = new ExpenseNode(expense);
        if (head == null) {
            head = newNode;
        } else {
            ExpenseNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public int size() {
        return size;
    }

    public ExpenseNode getHead() {
        return head;
    }
}

class BudgetNode {
    String category;
    double limit;
    BudgetNode next;

    public BudgetNode(String category, double limit) {
        this.category = category;
        this.limit = limit;
        this.next = null;
    }
}

class BudgetList {
    private BudgetNode head;
    private int size;

    public BudgetList() {
        head = null;
        size = 0;
    }

    public void add(String category, double limit) {
        BudgetNode newNode = new BudgetNode(category, limit);
        if (head == null) {
            head = newNode;
        } else {
            BudgetNode current = head;
            while (current.next != null) {
                if (current.category.equals(category)) {
                    current.limit = limit; // Update existing
                    return;
                }
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public Double getLimit(String category) {
        BudgetNode current = head;
        while (current != null) {
            if (current.category.equals(category)) {
                return current.limit;
            }
            current = current.next;
        }
        return null;
    }

    public BudgetNode getHead() {
        return head;
    }
}

class Expense {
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

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getDescription() { return description; }

    public String toFileString() {
        return category + "|" + amount + "|" + date + "|" + description;
    }

    public static Expense fromString(String str) {
        String[] parts = str.split("\\|");
        return new Expense(parts[0], Double.parseDouble(parts[1]), parts[2], parts[3]);
    }
}

class User {
    private String username;
    private String password;
    private ExpenseList expenses;
    private BudgetList budgets;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.expenses = new ExpenseList();
        this.budgets = new BudgetList();
    }

    public String getUsername() { return username; }

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        checkBudget(expense.getCategory());
    }

    private void checkBudget(String category) {
        Double limit = budgets.getLimit(category);
        if (limit != null) {
            double total = 0;
            ExpenseNode current = expenses.getHead();
            while (current != null) {
                if (current.data.getCategory().equals(category)) {
                    total += current.data.getAmount();
                }
                current = current.next;
            }
            if (total > limit) {
                System.out.println("\nWARNING: Budget exceeded for '" + category + "'");
            }
        }
    }

    public void setBudget(String category, double limit) {
        budgets.add(category, limit);
    }

    public void saveToFile(PrintWriter writer) {
        writer.println(username + "," + password);
        
        // Save budgets
        BudgetNode budgetNode = budgets.getHead();
        while (budgetNode != null) {
            writer.println("BUDGET:" + budgetNode.category + ":" + budgetNode.limit);
            budgetNode = budgetNode.next;
        }
        
        // Save expenses
        ExpenseNode expenseNode = expenses.getHead();
        while (expenseNode != null) {
            writer.println("EXPENSE:" + expenseNode.data.toFileString());
            expenseNode = expenseNode.next;
        }
        
        writer.println("END_USER");
    }

    public static User loadFromFile(BufferedReader reader) throws IOException {
        String line = reader.readLine();
        String[] userInfo = line.split(",");
        User user = new User(userInfo[0], userInfo[1]);

        while ((line = reader.readLine()) != null && !line.equals("END_USER")) {
            if (line.startsWith("BUDGET:")) {
                String[] parts = line.substring(7).split(":");
                user.setBudget(parts[0], Double.parseDouble(parts[1]));
            } else if (line.startsWith("EXPENSE:")) {
                user.addExpense(Expense.fromString(line.substring(8)));
            }
        }
        
        return user;
    }

    public void displayExpenses() {
        if (expenses.size() == 0) {
            System.out.println("\nNo expenses recorded yet.");
            return;
        }
        
        System.out.println("\nYour Expenses:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-15s %-10s %-12s %s\n", "Category", "Amount", "Date", "Description");
        System.out.println("--------------------------------------------------");
        
        ExpenseNode current = expenses.getHead();
        while (current != null) {
            Expense e = current.data;
            System.out.printf("%-15s %-10.2f %-12s %s\n", 
                e.getCategory(), e.getAmount(), e.getDate(), e.getDescription());
            current = current.next;
        }
        System.out.println("--------------------------------------------------");
    }
}

public class ExpenseTrackers {
    private static final String DATA_FILE = "expense_data.txt";
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n==== Expense Tracker ====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Select option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: registerUser(); break;
            case 2: loginUser(); break;
            case 3: System.exit(0);
            default: System.out.println("Invalid choice");
        }
    }

    private static void showUserMenu() {
        System.out.println("\n==== Welcome " + currentUser.getUsername() + " ====");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Set Budget");
        System.out.println("4. Logout");
        System.out.print("Select option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: addExpense(); break;
            case 2: currentUser.displayExpenses(); break;
            case 3: setBudget(); break;
            case 4: 
                saveUsers();
                currentUser = null; 
                break;
            default: System.out.println("Invalid choice");
        }
    }

    private static void registerUser() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine();
        
        if (userExists(username)) {
            System.out.println("Username exists!");
            return;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        currentUser = new User(username, password);
        saveUsers();
        System.out.println("Registration successful!");
    }

    private static boolean userExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ",")) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static void loginUser() {
        System.out.print("\nUsername: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ",")) {
                    if (line.split(",")[1].equals(password)) {
                        // Load user data
                        currentUser = User.loadFromFile(reader);
                        System.out.println("Login successful!");
                        return;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading user data");
        }
        System.out.println("Invalid credentials!");
    }

    private static void addExpense() {
        System.out.println("\n=== Add Expense ===");
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Date (dd/mm/yyyy): ");
        String date = scanner.nextLine();
        System.out.print("Description: ");
        String desc = scanner.nextLine();
        
        currentUser.addExpense(new Expense(category, amount, date, desc));
        saveUsers();
        System.out.println("Expense added!");
    }

    private static void setBudget() {
        System.out.println("\n=== Set Budget ===");
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Monthly Limit: ");
        double limit = scanner.nextDouble();
        scanner.nextLine();
        
        currentUser.setBudget(category, limit);
        saveUsers();
        System.out.println("Budget set for " + category);
    }

    private static void saveUsers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE, true))) {
            currentUser.saveToFile(writer);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}