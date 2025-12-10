import java.util.Scanner;
import java.util.ArrayList;

public class expensemanager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<expense> expenses = new ArrayList<>();

        boolean running = true;
        while (running) {
            System.out.println("==== Student Expense Manager ====");
            System.out.println("1. Add Expense");
            System.out.println("2. Add Discounted Expense");
            System.out.println("3. View All Expenses");
            System.out.println("4. Show Total Spending");
            System.out.println("5. Show Highest Expense");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter expense title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter expense amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    expense e = new expense(title, amount);
                    expenses.add(e);
                    System.out.println("Expense added successfully!");
                    break;

                case 2:
                    System.out.print("Enter expense title: ");
                    String discounttitle = scanner.nextLine();
                    System.out.print("Enter expense amount: ");
                    double discountamount = scanner.nextDouble();
                    System.out.print("Enter discount percentage: ");
                    double discountrate = scanner.nextDouble();
                    scanner.nextLine();
                    discountedexpense de = new discountedexpense(discounttitle, discountamount, discountrate);
                    expenses.add(de);
                    System.out.println("Discounted expense added successfully!");
                    break;

                case 3:
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded.");
                    } else {
                        System.out.println("All Expenses:");
                        for (expense exp : expenses) {
                            if (exp instanceof discountedexpense) {
                                System.out.println(exp.getType() + " Expense - Title: " + exp.getTitle()
                                    + ", Original Amount: " + exp.getOriginalAmount()
                                    + ", Amount: " + exp.getActualAmount());
                            } else {
                                System.out.println(exp.getType() + " Expense - Title: " + exp.getTitle()
                                    + ", Amount: " + exp.getActualAmount());
                            }
                        }
                    }
                    break;

                case 4:
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded.");
                    } else {
                        double total = 0;
                        for (expense exp : expenses) {
                            total += exp.getActualAmount();
                        }
                        System.out.println("Total Spending: " + total);
                    }
                    break;

                case 5:
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded.");
                    } else {
                        expense highest = expenses.get(0);
                        for (expense exp : expenses) {
                            if (exp.getActualAmount() > highest.getActualAmount()) {
                                highest = exp;
                            }
                        }
                        System.out.println("Highest expense - Title: " + highest.getTitle() + ", Amount: " + highest.getActualAmount());
                    }
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting the Expense Manager");
                    scanner.close();
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}  