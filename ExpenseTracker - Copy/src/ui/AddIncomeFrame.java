package ui;

import model.User;
import service.IncomeService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class AddIncomeFrame extends JFrame {
    private User currentUser;
    private DashboardFrame dashboard;
    private JTextField amountField;
    private JTextField sourceField;
    private JTextField dateField;
    private IncomeService incomeService = new IncomeService();

    public AddIncomeFrame(User user, DashboardFrame dashboard) {
        this.currentUser = user;
        this.dashboard = dashboard;
        setTitle("Add Income");
        setSize(450, 480);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BG_DARK);
        setLayout(new GridBagLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Title
        JLabel titleLabel = new JLabel("\u2795 Add Income");
        titleLabel.setFont(UIConstants.FONT_SUBTITLE);
        titleLabel.setForeground(UIConstants.ACCENT_SUCCESS);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(25));

        // Card
        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setMaximumSize(new Dimension(380, 320));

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

        // Source
        JLabel sourceLabel = UIConstants.createLabel("Source");
        sourceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(sourceLabel);
        card.add(Box.createVerticalStrut(5));
        sourceField = UIConstants.createStyledTextField();
        sourceField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        sourceField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(sourceField);
        card.add(Box.createVerticalStrut(12));

        // Date
        JLabel dateLabel = UIConstants.createLabel("Date (yyyy-MM-dd)");
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(5));
        dateField = UIConstants.createStyledTextField();
        dateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        dateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Default to today
        dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        card.add(dateField);
        card.add(Box.createVerticalStrut(20));

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(UIConstants.BG_CARD);

        JButton saveBtn = UIConstants.createStyledButton("Save", UIConstants.ACCENT_SUCCESS);
        saveBtn.setPreferredSize(new Dimension(140, 40));
        saveBtn.addActionListener(e -> saveIncome());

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

    private void saveIncome() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            String source = sourceField.getText().trim();
            Date date = Date.valueOf(dateField.getText().trim());

            String result = incomeService.addIncome(currentUser.getId(), amount, source, date);
            if ("SUCCESS".equals(result)) {
                JOptionPane.showMessageDialog(this, "Income added successfully!",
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
