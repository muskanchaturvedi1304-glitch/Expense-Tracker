package ui;

import model.Expense;
import model.Income;
import model.User;
import service.ReportService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class ReportFrame extends JFrame {
    private User currentUser;
    private ReportService reportService = new ReportService();
    private JTextField startDateField;
    private JTextField endDateField;
    private JComboBox<String> categoryBox;
    private DefaultTableModel resultModel;
    private JTable resultTable;
    private JLabel summaryLabel;

    public ReportFrame(User user) {
        this.currentUser = user;
        setTitle("Reports & Analytics");
        setSize(850, 650);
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

        JLabel title = new JLabel("\uD83D\uDCCA Reports & Analytics");
        title.setFont(UIConstants.FONT_SUBTITLE);
        title.setForeground(UIConstants.TEXT_PRIMARY);
        titleBar.add(title, BorderLayout.WEST);

        JButton backBtn = UIConstants.createStyledButton("Back", UIConstants.BG_HOVER);
        backBtn.setPreferredSize(new Dimension(100, 34));
        backBtn.addActionListener(e -> dispose());
        titleBar.add(backBtn, BorderLayout.EAST);

        add(titleBar, BorderLayout.NORTH);

        // Filter Panel
        JPanel filterPanel = UIConstants.createCardPanel();
        filterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 8));
        filterPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIConstants.BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel fromLabel = UIConstants.createLabel("From:");
        startDateField = UIConstants.createStyledTextField();
        startDateField.setPreferredSize(new Dimension(130, 32));
        startDateField.setText("2025-01-01");

        JLabel toLabel = UIConstants.createLabel("To:");
        endDateField = UIConstants.createStyledTextField();
        endDateField.setPreferredSize(new Dimension(130, 32));
        endDateField.setText(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));

        JLabel catLabel = UIConstants.createLabel("Category:");
        List<String> categories = reportService.getDistinctCategories(currentUser.getId());
        categories.add(0, "All");
        categoryBox = new JComboBox<>(categories.toArray(new String[0]));
        categoryBox.setFont(UIConstants.FONT_BODY);
        categoryBox.setBackground(UIConstants.BG_INPUT);
        categoryBox.setForeground(UIConstants.TEXT_PRIMARY);
        categoryBox.setPreferredSize(new Dimension(150, 32));

        JButton filterBtn = UIConstants.createStyledButton("Apply Filter", UIConstants.ACCENT_PRIMARY);
        filterBtn.setPreferredSize(new Dimension(130, 34));
        filterBtn.addActionListener(e -> applyFilter());

        filterPanel.add(fromLabel);
        filterPanel.add(startDateField);
        filterPanel.add(toLabel);
        filterPanel.add(endDateField);
        filterPanel.add(catLabel);
        filterPanel.add(categoryBox);
        filterPanel.add(filterBtn);

        add(filterPanel, BorderLayout.NORTH);

        // We need to combine title and filter
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(UIConstants.BG_DARK);
        topPanel.add(titleBar);
        topPanel.add(filterPanel);
        add(topPanel, BorderLayout.NORTH);

        // Result table
        String[] columns = {"Type", "Amount (₹)", "Source/Category", "Date", "Description"};
        resultModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        resultTable = new JTable(resultModel);
        resultTable.setFont(UIConstants.FONT_BODY);
        resultTable.setForeground(UIConstants.TEXT_PRIMARY);
        resultTable.setBackground(UIConstants.BG_CARD);
        resultTable.setGridColor(UIConstants.BORDER_COLOR);
        resultTable.setRowHeight(30);
        resultTable.setSelectionBackground(UIConstants.ACCENT_PRIMARY.darker());
        resultTable.setSelectionForeground(Color.WHITE);

        JTableHeader header = resultTable.getTableHeader();
        header.setFont(UIConstants.FONT_BODY_BOLD);
        header.setBackground(UIConstants.BG_INPUT);
        header.setForeground(UIConstants.TEXT_PRIMARY);

        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.getViewport().setBackground(UIConstants.BG_DARK);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Summary panel at bottom
        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        summaryPanel.setBackground(UIConstants.BG_CARD);
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        summaryLabel = new JLabel("Apply a filter to see results");
        summaryLabel.setFont(UIConstants.FONT_BODY_BOLD);
        summaryLabel.setForeground(UIConstants.TEXT_SECONDARY);
        summaryPanel.add(summaryLabel);
        add(summaryPanel, BorderLayout.SOUTH);

        // Auto-apply
        applyFilter();
    }

    private void applyFilter() {
        resultModel.setRowCount(0);
        try {
            Date startDate = Date.valueOf(startDateField.getText().trim());
            Date endDate = Date.valueOf(endDateField.getText().trim());
            String selectedCategory = (String) categoryBox.getSelectedItem();

            // Get income in range
            List<Income> incomes = reportService.getIncomeByDateRange(currentUser.getId(), startDate, endDate);
            double totalInc = 0;
            for (Income inc : incomes) {
                resultModel.addRow(new Object[]{
                    "INCOME",
                    String.format("%.2f", inc.getAmount()),
                    inc.getSource(),
                    inc.getDate().toString(),
                    ""
                });
                totalInc += inc.getAmount();
            }

            // Get expenses in range, optionally filtered by category
            List<Expense> expenses;
            if ("All".equals(selectedCategory)) {
                expenses = reportService.getExpensesByDateRange(currentUser.getId(), startDate, endDate);
            } else {
                expenses = reportService.getExpensesByCategory(currentUser.getId(), selectedCategory);
            }

            double totalExp = 0;
            for (Expense exp : expenses) {
                resultModel.addRow(new Object[]{
                    "EXPENSE",
                    String.format("%.2f", exp.getAmount()),
                    exp.getCategory(),
                    exp.getDate().toString(),
                    exp.getDescription()
                });
                totalExp += exp.getAmount();
            }

            double balance = totalInc - totalExp;
            summaryLabel.setText(String.format(
                "Income: ₹%.2f  |  Expenses: ₹%.2f  |  Net Balance: ₹%.2f  |  Records: %d",
                totalInc, totalExp, balance, incomes.size() + expenses.size()));
            summaryLabel.setForeground(balance >= 0 ? UIConstants.ACCENT_SUCCESS : UIConstants.ACCENT_DANGER);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid dates (yyyy-MM-dd).",
                    "Invalid Date", JOptionPane.WARNING_MESSAGE);
        }
    }
}
