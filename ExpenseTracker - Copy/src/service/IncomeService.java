package service;

import dao.IncomeDAO;
import model.Income;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IncomeService {
    private IncomeDAO incomeDAO = new IncomeDAO();

    public String addIncome(int userId, double amount, String source, Date date) {
        if (amount <= 0) return "Amount must be positive.";
        if (source == null || source.trim().isEmpty()) return "Source cannot be empty.";
        if (date == null) return "Date is required.";

        try {
            Income income = new Income(userId, amount, source.trim(), date);
            if (incomeDAO.addIncome(income)) {
                return "SUCCESS";
            }
            return "Failed to add income.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public List<Income> getAllByUser(int userId) {
        try {
            return incomeDAO.getAllByUser(userId);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String updateIncome(Income income) {
        if (income.getAmount() <= 0) return "Amount must be positive.";
        if (income.getSource() == null || income.getSource().trim().isEmpty()) return "Source cannot be empty.";
        try {
            if (incomeDAO.update(income)) {
                return "SUCCESS";
            }
            return "Failed to update income.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public boolean deleteIncome(int id) {
        try {
            return incomeDAO.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public double getTotalByUser(int userId) {
        try {
            return incomeDAO.getTotalByUser(userId);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<Income> getByDateRange(int userId, Date start, Date end) {
        try {
            return incomeDAO.getByDateRange(userId, start, end);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
