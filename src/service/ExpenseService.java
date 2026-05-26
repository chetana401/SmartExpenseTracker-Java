package service;

import database.DBConnection;
import model.Expense;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ExpenseService {

    public void addExpense(Expense expense) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO expenses(title, amount, category, date) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, expense.getTitle());
            pst.setDouble(2, expense.getAmount());
            pst.setString(3, expense.getCategory());
            pst.setString(4, expense.getDate());

            pst.executeUpdate();

            System.out.println("Expense Added Successfully!");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}