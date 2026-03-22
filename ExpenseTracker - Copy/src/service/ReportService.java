package service;

import model.Expense;
import model.Income;

import java.sql.Date;
import java.util.List;

public class ReportService {
    private IncomeService incomeService = new IncomeService();
    private ExpenseService expenseService = new ExpenseService();

    public List<Income> getIncomeByDateRange(int userId, Date start, Date end) {
        return incomeService.getByDateRange(userId, start, end);
    }

    public List<Expense> getExpensesByDateRange(int userId, Date start, Date end) {
        return expenseService.getByDateRange(userId, start, end);
    }

    public List<Expense> getExpensesByCategory(int userId, String category) {
        return expenseService.getByCategory(userId, category);
    }

    public List<String> getDistinctCategories(int userId) {
        return expenseService.getDistinctCategories(userId);
    }

    public double getTotalIncome(int userId) {
        return incomeService.getTotalByUser(userId);
    }

    public double getTotalExpenses(int userId) {
        return expenseService.getTotalByUser(userId);
    }

    public double getBalance(int userId) {
        return getTotalIncome(userId) - getTotalExpenses(userId);
    }
}
