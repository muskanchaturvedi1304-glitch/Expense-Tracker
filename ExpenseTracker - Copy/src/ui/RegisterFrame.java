package ui;

import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private AuthService authService = new AuthService();

    public RegisterFrame() {
        setTitle("Expense Tracker - Register");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BG_DARK);
        setLayout(new GridBagLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(UIConstants.BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Title
        JLabel iconLabel = new JLabel("\uD83D\uDCDD");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(iconLabel);
        mainPanel.add(Box.createVerticalStrut(10));

        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);

        JLabel subtitleLabel = new JLabel("Start tracking your finances today");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(UIConstants.TEXT_MUTED);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(30));

        // Card
        JPanel card = UIConstants.createCardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setMaximumSize(new Dimension(380, 350));

        // Username
        JLabel userLabel = UIConstants.createLabel("Username");
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(userLabel);
        card.add(Box.createVerticalStrut(5));
        usernameField = UIConstants.createStyledTextField();
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(usernameField);
        card.add(Box.createVerticalStrut(12));

        // Password
        JLabel passLabel = UIConstants.createLabel("Password");
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(passLabel);
        card.add(Box.createVerticalStrut(5));
        passwordField = UIConstants.createStyledPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(passwordField);
        card.add(Box.createVerticalStrut(12));

        // Confirm Password
        JLabel confirmLabel = UIConstants.createLabel("Confirm Password");
        confirmLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(confirmLabel);
        card.add(Box.createVerticalStrut(5));
        confirmPasswordField = UIConstants.createStyledPasswordField();
        confirmPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        confirmPasswordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(confirmPasswordField);
        card.add(Box.createVerticalStrut(25));

        // Register button
        JButton registerBtn = UIConstants.createStyledButton("Create Account", UIConstants.ACCENT_SUCCESS);
        registerBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        registerBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerBtn.addActionListener(e -> performRegister());
        card.add(registerBtn);

        mainPanel.add(card);
        mainPanel.add(Box.createVerticalStrut(20));

        // Login link
        JPanel linkPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        linkPanel.setBackground(UIConstants.BG_DARK);
        JLabel hasAccountLabel = new JLabel("Already have an account? ");
        hasAccountLabel.setFont(UIConstants.FONT_SMALL);
        hasAccountLabel.setForeground(UIConstants.TEXT_MUTED);

        JButton loginLink = new JButton("Sign In");
        loginLink.setFont(UIConstants.FONT_SMALL);
        loginLink.setForeground(UIConstants.ACCENT_PRIMARY);
        loginLink.setContentAreaFilled(false);
        loginLink.setBorderPainted(false);
        loginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginLink.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        linkPanel.add(hasAccountLabel);
        linkPanel.add(loginLink);
        mainPanel.add(linkPanel);

        add(mainPanel);
        getRootPane().setDefaultButton(registerBtn);
    }

    private void performRegister() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.trim().isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String result = authService.register(username, password);
        if ("SUCCESS".equals(result)) {
            JOptionPane.showMessageDialog(this, "Registration successful! You can now login.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result,
                    "Registration Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
