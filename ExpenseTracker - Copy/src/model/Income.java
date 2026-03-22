package model;

import java.sql.Date;

public class Income {
    private int id;
    private int userId;
    private double amount;
    private String source;
    private Date date;

    public Income() {}

    public Income(int id, int userId, double amount, String source, Date date) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.source = source;
        this.date = date;
    }

    public Income(int userId, double amount, String source, Date date) {
        this.userId = userId;
        this.amount = amount;
        this.source = source;
        this.date = date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}
