package service;

import dao.ExpenseDAO;
import model.Expense;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    public String addExpense(int userId, double amount, String category, Date date, String description) {
        if (amount <= 0) return "Amount must be positive.";
        if (category == null || category.trim().isEmpty()) return "Category cannot be empty.";
        if (date == null) return "Date is required.";

        try {
            Expense expense = new Expense(userId, amount, category.trim(), date,
                    description != null ? description.trim() : "");
            if (expenseDAO.addExpense(expense)) {
                return "SUCCESS";
            }
            return "Failed to add expense.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public List<Expense> getAllByUser(int userId) {
        try {
            return expenseDAO.getAllByUser(userId);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String updateExpense(Expense expense) {
        if (expense.getAmount() <= 0) return "Amount must be positive.";
        if (expense.getCategory() == null || expense.getCategory().trim().isEmpty()) return "Category cannot be empty.";
        try {
            if (expenseDAO.update(expense)) {
                return "SUCCESS";
            }
            return "Failed to update expense.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public boolean deleteExpense(int id) {
        try {
            return expenseDAO.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public double getTotalByUser(int userId) {
        try {
            return expenseDAO.getTotalByUser(userId);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<Expense> getByDateRange(int userId, Date start, Date end) {
        try {
            return expenseDAO.getByDateRange(userId, start, end);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Expense> getByCategory(int userId, String category) {
        try {
            return expenseDAO.getByCategory(userId, category);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<String> getDistinctCategories(int userId) {
        try {
            return expenseDAO.getDistinctCategories(userId);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
