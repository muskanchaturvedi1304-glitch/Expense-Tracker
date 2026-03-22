package ui;

import model.User;
import service.ReportService;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private User currentUser;
    private ReportService reportService = new ReportService();

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Expense Tracker - Dashboard");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BG_DARK);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UIConstants.BG_CARD);
        topBar.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!");
        welcomeLabel.setFont(UIConstants.FONT_SUBTITLE);
        welcomeLabel.setForeground(UIConstants.TEXT_PRIMARY);
        topBar.add(welcomeLabel, BorderLayout.WEST);

        JButton logoutBtn = UIConstants.createStyledButton("Logout", UIConstants.ACCENT_DANGER);
        logoutBtn.setPreferredSize(new Dimension(120, 36));
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        topBar.add(logoutBtn, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // Center content
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(UIConstants.BG_DARK);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Summary cards
        JPanel cardsRow = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsRow.setBackground(UIConstants.BG_DARK);
        cardsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        double totalIncome = reportService.getTotalIncome(currentUser.getId());
        double totalExpenses = reportService.getTotalExpenses(currentUser.getId());
        double balance = reportService.getBalance(currentUser.getId());

        cardsRow.add(createSummaryCard("Total Income", String.format("₹ %.2f", totalIncome),
                UIConstants.ACCENT_SUCCESS, "\u2191"));
        cardsRow.add(createSummaryCard("Total Expenses", String.format("₹ %.2f", totalExpenses),
                UIConstants.ACCENT_DANGER, "\u2193"));
        cardsRow.add(createSummaryCard("Balance", String.format("₹ %.2f", balance),
                balance >= 0 ? UIConstants.ACCENT_INFO : UIConstants.ACCENT_WARNING, "\u2261"));

        centerPanel.add(cardsRow);
        centerPanel.add(Box.createVerticalStrut(35));

        // Section Title
        JLabel actionsTitle = new JLabel("Quick Actions");
        actionsTitle.setFont(UIConstants.FONT_SUBTITLE);
        actionsTitle.setForeground(UIConstants.TEXT_PRIMARY);
        actionsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(actionsTitle);
        centerPanel.add(Box.createVerticalStrut(15));

        // Action buttons - Row 1
        JPanel row1 = new JPanel(new GridLayout(1, 3, 15, 0));
        row1.setBackground(UIConstants.BG_DARK);
        row1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        row1.add(createActionCard("Add Income", "\u2795", UIConstants.ACCENT_SUCCESS, () -> {
            new AddIncomeFrame(currentUser, this).setVisible(true);
        }));
        row1.add(createActionCard("Add Expense", "\u2796", UIConstants.ACCENT_DANGER, () -> {
            new AddExpenseFrame(currentUser, this).setVisible(true);
        }));
        row1.add(createActionCard("Transactions", "\uD83D\uDCCB", UIConstants.ACCENT_INFO, () -> {
            new ViewTransactionsFrame(currentUser, this).setVisible(true);
        }));

        centerPanel.add(row1);
        centerPanel.add(Box.createVerticalStrut(15));

        // Action buttons - Row 2
        JPanel row2 = new JPanel(new GridLayout(1, 3, 15, 0));
        row2.setBackground(UIConstants.BG_DARK);
        row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        row2.add(createActionCard("Reports", "\uD83D\uDCCA", UIConstants.ACCENT_WARNING, () -> {
            new ReportFrame(currentUser).setVisible(true);
        }));

        // Spacers
        JPanel spacer1 = new JPanel();
        spacer1.setBackground(UIConstants.BG_DARK);
        JPanel spacer2 = new JPanel();
        spacer2.setBackground(UIConstants.BG_DARK);
        row2.add(spacer1);
        row2.add(spacer2);

        centerPanel.add(row2);

        add(centerPanel, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(UIConstants.BG_CARD);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JLabel footerLabel = new JLabel("Expense Tracker v1.0 | Manage your finances wisely");
        footerLabel.setFont(UIConstants.FONT_SMALL);
        footerLabel.setForeground(UIConstants.TEXT_MUTED);
        footer.add(footerLabel);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createSummaryCard(String title, String value, Color accentColor, String icon) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UIConstants.BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(accentColor.darker(), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        iconLbl.setForeground(accentColor);
        iconLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(iconLbl);
        card.add(Box.createVerticalStrut(8));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(UIConstants.FONT_SMALL);
        titleLbl.setForeground(UIConstants.TEXT_SECONDARY);
        titleLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLbl);
        card.add(Box.createVerticalStrut(5));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(UIConstants.FONT_LARGE);
        valueLbl.setForeground(accentColor);
        valueLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(valueLbl);

        return card;
    }

    private JPanel createActionCard(String text, String icon, Color color, Runnable action) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UIConstants.BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel iconLbl = new JLabel(icon + "  " + text);
        iconLbl.setFont(UIConstants.FONT_BODY_BOLD);
        iconLbl.setForeground(color);
        card.add(iconLbl, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.run();
            }
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(UIConstants.BG_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(UIConstants.BG_CARD);
            }
        });

        return card;
    }

    public void refreshDashboard() {
        getContentPane().removeAll();
        initUI();
        revalidate();
        repaint();
    }
}
