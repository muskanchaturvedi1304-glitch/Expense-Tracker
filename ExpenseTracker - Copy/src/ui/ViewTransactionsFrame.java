package ui;

import model.Expense;
import model.Income;
import model.User;
import service.ExpenseService;
import service.IncomeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class ViewTransactionsFrame extends JFrame {
    private User currentUser;
    private DashboardFrame dashboard;
    private IncomeService incomeService = new IncomeService();
    private ExpenseService expenseService = new ExpenseService();
    private JTable incomeTable;
    private JTable expenseTable;
    private DefaultTableModel incomeModel;
    private DefaultTableModel expenseModel;

    public ViewTransactionsFrame(User user, DashboardFrame dashboard) {
        this.currentUser = user;
        this.dashboard = dashboard;
        setTitle("View Transactions");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BG_DARK);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Title bar
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setBackground(UIConstants.BG_CARD);
        titleBar.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel("\uD83D\uDCCB Transactions");
        title.setFont(UIConstants.FONT_SUBTITLE);
        title.setForeground(UIConstants.TEXT_PRIMARY);
        titleBar.add(title, BorderLayout.WEST);

        JButton backBtn = UIConstants.createStyledButton("Back", UIConstants.BG_HOVER);
        backBtn.setPreferredSize(new Dimension(100, 34));
        backBtn.addActionListener(e -> dispose());
        titleBar.add(backBtn, BorderLayout.EAST);

        add(titleBar, BorderLayout.NORTH);

        // Tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIConstants.FONT_BODY_BOLD);
        tabbedPane.setBackground(UIConstants.BG_DARK);
        tabbedPane.setForeground(UIConstants.TEXT_PRIMARY);

        // Income Tab
        JPanel incomePanel = createIncomeTab();
        tabbedPane.addTab("💰 Income", incomePanel);

        // Expense Tab
        JPanel expensePanel = createExpenseTab();
        tabbedPane.addTab("💸 Expenses", expensePanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createIncomeTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIConstants.BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {"ID", "Amount (₹)", "Source", "Date"};
        incomeModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        incomeTable = createStyledTable(incomeModel);
        loadIncomeData();

        JScrollPane scrollPane = new JScrollPane(incomeTable);
        scrollPane.getViewport().setBackground(UIConstants.BG_DARK);
        scrollPane.setBorder(BorderFactory.createLineBorder(UIConstants.BORDER_COLOR));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(UIConstants.BG_DARK);

        JButton editBtn = UIConstants.createStyledButton("Edit", UIConstants.ACCENT_INFO);
        editBtn.setPreferredSize(new Dimension(120, 36));
        editBtn.addActionListener(e -> editIncome());

        JButton deleteBtn = UIConstants.createStyledButton("Delete", UIConstants.ACCENT_DANGER);
        deleteBtn.setPreferredSize(new Dimension(120, 36));
        deleteBtn.addActionListener(e -> deleteIncome());

        JButton refreshBtn = UIConstants.createStyledButton("Refresh", UIConstants.ACCENT_PRIMARY);
        refreshBtn.setPreferredSize(new Dimension(120, 36));
        refreshBtn.addActionListener(e -> loadIncomeData());

        btnPanel.add(refreshBtn);
        btnPanel.add(editBtn);
        btnPanel.add(deleteBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createExpenseTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIConstants.BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {"ID", "Amount (₹)", "Category", "Date", "Description"};
        expenseModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        expenseTable = createStyledTable(expenseModel);
        loadExpenseData();

        JScrollPane scrollPane = new JScrollPane(expenseTable);
        scrollPane.getViewport().setBackground(UIConstants.BG_DARK);
        scrollPane.setBorder(BorderFactory.createLineBorder(UIConstants.BORDER_COLOR));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(UIConstants.BG_DARK);

        JButton editBtn = UIConstants.createStyledButton("Edit", UIConstants.ACCENT_INFO);
        editBtn.setPreferredSize(new Dimension(120, 36));
        editBtn.addActionListener(e -> editExpense());

        JButton deleteBtn = UIConstants.createStyledButton("Delete", UIConstants.ACCENT_DANGER);
        deleteBtn.setPreferredSize(new Dimension(120, 36));
        deleteBtn.addActionListener(e -> deleteExpense());

        JButton refreshBtn = UIConstants.createStyledButton("Refresh", UIConstants.ACCENT_PRIMARY);
        refreshBtn.setPreferredSize(new Dimension(120, 36));
        refreshBtn.addActionListener(e -> loadExpenseData());

        btnPanel.add(refreshBtn);
        btnPanel.add(editBtn);
        btnPanel.add(deleteBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(UIConstants.FONT_BODY);
        table.setForeground(UIConstants.TEXT_PRIMARY);
        table.setBackground(UIConstants.BG_CARD);
        table.setGridColor(UIConstants.BORDER_COLOR);
        table.setRowHeight(32);
        table.setSelectionBackground(UIConstants.ACCENT_PRIMARY.darker());
        table.setSelectionForeground(Color.WHITE);
        table.setShowGrid(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(UIConstants.FONT_BODY_BOLD);
        header.setBackground(UIConstants.BG_INPUT);
        header.setForeground(UIConstants.TEXT_PRIMARY);
        header.setBorder(BorderFactory.createLineBorder(UIConstants.BORDER_COLOR));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setBackground(UIConstants.BG_CARD);
        renderer.setForeground(UIConstants.TEXT_PRIMARY);

        return table;
    }

    private void loadIncomeData() {
        incomeModel.setRowCount(0);
        List<Income> incomes = incomeService.getAllByUser(currentUser.getId());
        for (Income inc : incomes) {
            incomeModel.addRow(new Object[]{
                inc.getId(),
                String.format("%.2f", inc.getAmount()),
                inc.getSource(),
                inc.getDate().toString()
            });
        }
    }

    private void loadExpenseData() {
        expenseModel.setRowCount(0);
        List<Expense> expenses = expenseService.getAllByUser(currentUser.getId());
        for (Expense exp : expenses) {
            expenseModel.addRow(new Object[]{
                exp.getId(),
                String.format("%.2f", exp.getAmount()),
                exp.getCategory(),
                exp.getDate().toString(),
                exp.getDescription()
            });
        }
    }

    private void editIncome() {
        int row = incomeTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an income record to edit.");
            return;
        }
        int id = (int) incomeModel.getValueAt(row, 0);
        String amountStr = JOptionPane.showInputDialog(this, "New Amount:",
                incomeModel.getValueAt(row, 1));
        if (amountStr == null) return;
        String source = JOptionPane.showInputDialog(this, "New Source:",
                incomeModel.getValueAt(row, 2));
        if (source == null) return;
        String dateStr = JOptionPane.showInputDialog(this, "New Date (yyyy-MM-dd):",
                incomeModel.getValueAt(row, 3));
        if (dateStr == null) return;

        try {
            Income income = new Income(id, currentUser.getId(),
                    Double.parseDouble(amountStr), source, Date.valueOf(dateStr));
            String result = incomeService.updateIncome(income);
            if ("SUCCESS".equals(result)) {
                JOptionPane.showMessageDialog(this, "Income updated!");
                loadIncomeData();
                if (dashboard != null) dashboard.refreshDashboard();
            } else {
                JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteIncome() {
        int row = incomeTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an income record to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) incomeModel.getValueAt(row, 0);
            if (incomeService.deleteIncome(id)) {
                JOptionPane.showMessageDialog(this, "Income deleted!");
                loadIncomeData();
                if (dashboard != null) dashboard.refreshDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editExpense() {
        int row = expenseTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an expense record to edit.");
            return;
        }
        int id = (int) expenseModel.getValueAt(row, 0);
        String amountStr = JOptionPane.showInputDialog(this, "New Amount:",
                expenseModel.getValueAt(row, 1));
        if (amountStr == null) return;
        String category = JOptionPane.showInputDialog(this, "New Category:",
                expenseModel.getValueAt(row, 2));
        if (category == null) return;
        String dateStr = JOptionPane.showInputDialog(this, "New Date (yyyy-MM-dd):",
                expenseModel.getValueAt(row, 3));
        if (dateStr == null) return;
        String desc = JOptionPane.showInputDialog(this, "New Description:",
                expenseModel.getValueAt(row, 4));
        if (desc == null) desc = "";

        try {
            Expense expense = new Expense(id, currentUser.getId(),
                    Double.parseDouble(amountStr), category, Date.valueOf(dateStr), desc);
            String result = expenseService.updateExpense(expense);
            if ("SUCCESS".equals(result)) {
                JOptionPane.showMessageDialog(this, "Expense updated!");
                loadExpenseData();
                if (dashboard != null) dashboard.refreshDashboard();
            } else {
                JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteExpense() {
        int row = expenseTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an expense record to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) expenseModel.getValueAt(row, 0);
            if (expenseService.deleteExpense(id)) {
                JOptionPane.showMessageDialog(this, "Expense deleted!");
                loadExpenseData();
                if (dashboard != null) dashboard.refreshDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
