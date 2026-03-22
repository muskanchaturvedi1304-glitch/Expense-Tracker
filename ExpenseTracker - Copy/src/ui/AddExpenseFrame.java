package ui;

import model.User;
import service.ExpenseService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class AddExpenseFrame extends JFrame {
    private User currentUser;
    private DashboardFrame dashboard;
    private JTextField amountField;
    private JComboBox<String> categoryBox;
    private JTextField dateField;
    private JTextField descriptionField;
    private ExpenseService expenseService = new ExpenseService();

    private static final String[] CATEGORIES = {
        "Food & Dining", "Transportation", "Shopping", "Bills & Utilities",
        "Entertainment", "Health & Medical", "Education", "Travel",
        "Groceries", "Rent", "Insurance", "Others"
    };

    public AddExpenseFrame(User user, DashboardFrame dashboard) {
        this.currentUser = user;
        this.dashboard = dashboard;
        setTitle("Add Expense");
        setSize(450, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BG_DARK);
        setLayout(new GridBagLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Title
        JLabel titleLabel = new JLabel("\u2796 Add Expense");
        titleLabel.setFont(UIConstants.FONT_SUBTITLE);
        titleLabel.setForeground(UIConstants.ACCENT_DANGER);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(25));

        // Card
        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setMaximumSize(new Dimension(380, 420));

        // Amount
        JLabel amountLabel = UIConstants.createLabel("Amount (₹)");
        amountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(amountLabel);
        card.add(Box.createVerticalStrut(5));
        amountField = UIConstants.createStyledTextField();
        amountField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        amountField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(amountField);
        card.add(Box.createVerticalStrut(12));

        // Category
        JLabel catLabel = UIConstants.createLabel("Category");
        catLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(catLabel);
        card.add(Box.createVerticalStrut(5));
        categoryBox = new JComboBox<>(CATEGORIES);
        categoryBox.setFont(UIConstants.FONT_BODY);
        categoryBox.setBackground(UIConstants.BG_INPUT);
        categoryBox.setForeground(UIConstants.TEXT_PRIMARY);
        categoryBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        categoryBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(categoryBox);
        card.add(Box.createVerticalStrut(12));

        // Date
        JLabel dateLabel = UIConstants.createLabel("Date (yyyy-MM-dd)");
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(5));
        dateField = UIConstants.createStyledTextField();
        dateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        dateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        card.add(dateField);
        card.add(Box.createVerticalStrut(12));

        // Description
        JLabel descLabel = UIConstants.createLabel("Description (optional)");
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(descLabel);
        card.add(Box.createVerticalStrut(5));
        descriptionField = UIConstants.createStyledTextField();
        descriptionField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        descriptionField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(descriptionField);
        card.add(Box.createVerticalStrut(20));

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(UIConstants.BG_CARD);

        JButton saveBtn = UIConstants.createStyledButton("Save", UIConstants.ACCENT_DANGER);
        saveBtn.setPreferredSize(new Dimension(140, 40));
        saveBtn.addActionListener(e -> saveExpense());

        JButton cancelBtn = UIConstants.createStyledButton("Cancel", UIConstants.BG_HOVER);
        cancelBtn.setPreferredSize(new Dimension(140, 40));
        cancelBtn.addActionListener(e -> dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(btnPanel);

        mainPanel.add(card);
        add(mainPanel);
    }

    private void saveExpense() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            String category = (String) categoryBox.getSelectedItem();
            Date date = Date.valueOf(dateField.getText().trim());
            String description = descriptionField.getText().trim();

            String result = expenseService.addExpense(currentUser.getId(), amount, category, date, description);
            if ("SUCCESS".equals(result)) {
                JOptionPane.showMessageDialog(this, "Expense added successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                if (dashboard != null) dashboard.refreshDashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date (yyyy-MM-dd).",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }
}
