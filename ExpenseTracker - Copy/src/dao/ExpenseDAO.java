package dao;

import model.Expense;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public boolean addExpense(Expense expense) throws SQLException {
        String sql = "INSERT INTO expenses (user_id, amount, category, date, description) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, expense.getUserId());
        ps.setDouble(2, expense.getAmount());
        ps.setString(3, expense.getCategory());
        ps.setDate(4, expense.getDate());
        ps.setString(5, expense.getDescription());
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public List<Expense> getAllByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE user_id = ? ORDER BY date DESC";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        List<Expense> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Expense(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getDouble("amount"),
                rs.getString("category"),
                rs.getDate("date"),
                rs.getString("description")
            ));
        }
        rs.close();
        ps.close();
        return list;
    }

    public boolean update(Expense expense) throws SQLException {
        String sql = "UPDATE expenses SET amount = ?, category = ?, date = ?, description = ? WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, expense.getAmount());
        ps.setString(2, expense.getCategory());
        ps.setDate(3, expense.getDate());
        ps.setString(4, expense.getDescription());
        ps.setInt(5, expense.getId());
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM expenses WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public double getTotalByUser(int userId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM expenses WHERE user_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        double total = 0;
        if (rs.next()) {
            total = rs.getDouble("total");
        }
        rs.close();
        ps.close();
        return total;
    }

    public List<Expense> getByDateRange(int userId, Date startDate, Date endDate) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE user_id = ? AND date BETWEEN ? AND ? ORDER BY date DESC";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setDate(2, startDate);
        ps.setDate(3, endDate);
        ResultSet rs = ps.executeQuery();
        List<Expense> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Expense(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getDouble("amount"),
                rs.getString("category"),
                rs.getDate("date"),
                rs.getString("description")
            ));
        }
        rs.close();
        ps.close();
        return list;
    }

    public List<Expense> getByCategory(int userId, String category) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE user_id = ? AND category = ? ORDER BY date DESC";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setString(2, category);
        ResultSet rs = ps.executeQuery();
        List<Expense> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Expense(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getDouble("amount"),
                rs.getString("category"),
                rs.getDate("date"),
                rs.getString("description")
            ));
        }
        rs.close();
        ps.close();
        return list;
    }

    public List<String> getDistinctCategories(int userId) throws SQLException {
        String sql = "SELECT DISTINCT category FROM expenses WHERE user_id = ? ORDER BY category";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        List<String> categories = new ArrayList<>();
        while (rs.next()) {
            categories.add(rs.getString("category"));
        }
        rs.close();
        ps.close();
        return categories;
    }
}
