import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    private String description;
    private double amount;
    private String category;

    public Transaction(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return String.format(
                "Category: %-12s | Description: %-20s | Amount: Rs. %.2f",
                category, description, amount);
    }
}

public class ExpenseTracker {

    private static final ArrayList<Transaction> transactions = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        transactions.add(new Transaction("Groceries", 450, "Food"));
        transactions.add(new Transaction("Bus Pass", 200, "Travel"));

        while (true) {

            System.out.println("\n===== SMART EXPENSE TRACKER =====");
            System.out.println("1. Add New Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Spending Summary");
            System.out.println("4. Delete Expense");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = getValidIntegerInput();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewExpenses();
                    break;

                case 3:
                    viewSummary();
                    break;

                case 4:
                    deleteExpense();
                    break;

                case 5:
                    System.out.println("Thank you for using Expense Tracker!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private static void addExpense() {

        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Enter Amount: Rs. ");
        double amount = getValidDoubleInput();

        transactions.add(
                new Transaction(description, amount, category));

        System.out.println("Expense Added Successfully!");
    }

    private static void viewExpenses() {

        if (transactions.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        System.out.println("\n===== ALL EXPENSES =====");

        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". "
                    + transactions.get(i));
        }
    }

    private static void viewSummary() {

        if (transactions.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        double total = 0;
        double food = 0;
        double travel = 0;
        double others = 0;

        for (Transaction t : transactions) {

            total += t.getAmount();

            if (t.getCategory().equalsIgnoreCase("Food")) {
                food += t.getAmount();
            } else if (t.getCategory().equalsIgnoreCase("Travel")) {
                travel += t.getAmount();
            } else {
                others += t.getAmount();
            }
        }

        System.out.println("\n===== FINANCIAL SUMMARY =====");

        System.out.printf("Total Spending : Rs. %.2f%n", total);

        System.out.println("\nCategory-wise Spending");

        System.out.printf("Food   : Rs. %.2f%n", food);
        System.out.printf("Travel : Rs. %.2f%n", travel);
        System.out.printf("Others : Rs. %.2f%n", others);

        System.out.println("\nTotal Transactions: "
                + transactions.size());
    }

    private static void deleteExpense() {

        if (transactions.isEmpty()) {
            System.out.println("No expenses available.");
            return;
        }

        viewExpenses();

        System.out.print("\nEnter Expense Number to Delete: ");

        int index = getValidIntegerInput();

        if (index < 1 || index > transactions.size()) {
            System.out.println("Invalid Expense Number.");
            return;
        }

        transactions.remove(index - 1);

        System.out.println("Expense Deleted Successfully!");
    }

    private static int getValidIntegerInput() {

        while (true) {

            try {
                return Integer.parseInt(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid Input. Enter a Number: ");
            }
        }
    }

    private static double getValidDoubleInput() {

        while (true) {

            try {
                return Double.parseDouble(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid Amount. Enter Again: ");
            }
        }
    }
}