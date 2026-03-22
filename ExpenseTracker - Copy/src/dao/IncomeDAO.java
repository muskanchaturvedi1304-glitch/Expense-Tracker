package dao;

import model.Income;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncomeDAO {

    public boolean addIncome(Income income) throws SQLException {
        String sql = "INSERT INTO income (user_id, amount, source, date) VALUES (?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, income.getUserId());
        ps.setDouble(2, income.getAmount());
        ps.setString(3, income.getSource());
        ps.setDate(4, income.getDate());
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public List<Income> getAllByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM income WHERE user_id = ? ORDER BY date DESC";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        List<Income> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Income(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getDouble("amount"),
                rs.getString("source"),
                rs.getDate("date")
            ));
        }
        rs.close();
        ps.close();
        return list;
    }

    public boolean update(Income income) throws SQLException {
        String sql = "UPDATE income SET amount = ?, source = ?, date = ? WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, income.getAmount());
        ps.setString(2, income.getSource());
        ps.setDate(3, income.getDate());
        ps.setInt(4, income.getId());
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM income WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    public double getTotalByUser(int userId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM income WHERE user_id = ?";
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

    public List<Income> getByDateRange(int userId, Date startDate, Date endDate) throws SQLException {
        String sql = "SELECT * FROM income WHERE user_id = ? AND date BETWEEN ? AND ? ORDER BY date DESC";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setDate(2, startDate);
        ps.setDate(3, endDate);
        ResultSet rs = ps.executeQuery();
        List<Income> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Income(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getDouble("amount"),
                rs.getString("source"),
                rs.getDate("date")
            ));
        }
        rs.close();
        ps.close();
        return list;
    }
}
