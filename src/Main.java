package main;

import model.Expense;
import service.ExpenseService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseService service = new ExpenseService();

        System.out.println("===== SMART EXPENSE TRACKER =====");

        System.out.print("Enter Expense Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Expense expense = new Expense(title, amount, category, date);

        service.addExpense(expense);

    }
}