package ui;

import java.awt.*;

public class UIConstants {
    // Colors - Modern dark theme
    public static final Color BG_DARK = new Color(18, 18, 24);
    public static final Color BG_CARD = new Color(30, 30, 45);
    public static final Color BG_INPUT = new Color(40, 40, 60);
    public static final Color BG_HOVER = new Color(50, 50, 75);

    public static final Color ACCENT_PRIMARY = new Color(99, 102, 241);    // Indigo
    public static final Color ACCENT_SUCCESS = new Color(16, 185, 129);    // Green
    public static final Color ACCENT_DANGER = new Color(239, 68, 68);      // Red
    public static final Color ACCENT_WARNING = new Color(245, 158, 11);    // Amber
    public static final Color ACCENT_INFO = new Color(59, 130, 246);       // Blue

    public static final Color TEXT_PRIMARY = new Color(240, 240, 255);
    public static final Color TEXT_SECONDARY = new Color(160, 160, 190);
    public static final Color TEXT_MUTED = new Color(100, 100, 130);

    public static final Color BORDER_COLOR = new Color(55, 55, 80);

    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_LARGE = new Font("Segoe UI", Font.BOLD, 36);

    // Dimensions
    public static final Dimension BUTTON_SIZE = new Dimension(200, 42);
    public static final Dimension INPUT_SIZE = new Dimension(300, 38);
    public static final int PADDING = 20;
    public static final int CARD_RADIUS = 15;

    // Utility methods
    public static javax.swing.JButton createStyledButton(String text, Color bgColor) {
        javax.swing.JButton button = new javax.swing.JButton(text);
        button.setFont(FONT_BODY_BOLD);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(BUTTON_SIZE);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color original = bgColor;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(original.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(original);
            }
        });
        return button;
    }

    public static javax.swing.JTextField createStyledTextField() {
        javax.swing.JTextField field = new javax.swing.JTextField();
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(BG_INPUT);
        field.setCaretColor(TEXT_PRIMARY);
        field.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(BORDER_COLOR, 1),
            javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setPreferredSize(INPUT_SIZE);
        return field;
    }

    public static javax.swing.JPasswordField createStyledPasswordField() {
        javax.swing.JPasswordField field = new javax.swing.JPasswordField();
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(BG_INPUT);
        field.setCaretColor(TEXT_PRIMARY);
        field.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(BORDER_COLOR, 1),
            javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setPreferredSize(INPUT_SIZE);
        return field;
    }

    public static javax.swing.JLabel createLabel(String text) {
        javax.swing.JLabel label = new javax.swing.JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }

    public static javax.swing.JPanel createCardPanel() {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setBackground(BG_CARD);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(BORDER_COLOR, 1),
            javax.swing.BorderFactory.createEmptyBorder(PADDING, PADDING, PADDING, PADDING)
        ));
        return panel;
    }
}
