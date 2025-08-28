package ui;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class HomePage extends JFrame {

    private boolean loggedIn = false; //  login state needs to be true for direct login

    public HomePage() {
        setTitle("Employee Management System - Home");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- Left Navigation Panel ----------
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
//        navPanel.setBackground(new Color(178, 0, 245));
        navPanel.setBackground(new Color(255, 255, 255));
        navPanel.setPreferredSize(new Dimension(200, getHeight()));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        int buttonSpacing = 15;
        

        // ---------- Buttons ----------
        JButton loginBtn = new JButton("Login OR SignUp");
        styleButton(loginBtn, new Color(34, 197, 94), new Color(52, 211, 153));

        JButton empFormBtn = new JButton("Manage Employees");
        styleButton(empFormBtn, new Color(59, 130, 246), new Color(96, 165, 250));

        JButton viewBtn = new JButton("View All Employees");
        styleButton(viewBtn, new Color(0, 191, 165), new Color(45, 212, 191));

        JButton logoutBtn = new JButton("Log Out");
        styleButton(logoutBtn, new Color(220, 38, 38), new Color(185, 28, 28));

        // Adding buttons to navPanel
        navPanel.add(loginBtn);
        navPanel.add(Box.createRigidArea(new Dimension(0, buttonSpacing)));
        navPanel.add(empFormBtn);
        navPanel.add(Box.createRigidArea(new Dimension(0, buttonSpacing)));
        navPanel.add(viewBtn);
        navPanel.add(Box.createRigidArea(new Dimension(0, buttonSpacing)));
        navPanel.add(logoutBtn);

        add(navPanel, BorderLayout.WEST);

        // ---------- Main Panel ----------
        JPanel mainPanel = new JPanel() {
//            ImageIcon icon = new ImageIcon("images/background.jpeg");
        	ImageIcon icon = new ImageIcon(getClass().getResource("/images/background.jpg"));
            Image img = icon.getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainPanel.setLayout(new BorderLayout()); 
        add(mainPanel, BorderLayout.CENTER);

        // ---------- Welcome Label ----------
        JLabel welcomeLabel = new JLabel("Welcome to Employee Management System", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
//        welcomeLabel.setForeground(Color.RED);
        welcomeLabel.setForeground(new Color(123, 104, 238)); //Dark Lavender Color

        welcomeLabel.setPreferredSize(new Dimension(600, 80));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH); // Label on Top of the panel

        // ---------- Button Actions ----------
        loginBtn.addActionListener(e -> {
            new login(this); //  HomePage reference to login
        });

        empFormBtn.addActionListener(e -> {
            if (!loggedIn) {
                JOptionPane.showMessageDialog(this, "Please login first!");
                return;
            }
            new EmployeeForm();
        });

        viewBtn.addActionListener(e -> {
            if (!loggedIn) {
                JOptionPane.showMessageDialog(this, "Please login first!");
                return;
            }
            new EmployeeList();
        });

        logoutBtn.addActionListener(e -> {
            if (!loggedIn) {
                JOptionPane.showMessageDialog(this, "You are not logged in!");
                return;
            }
            loggedIn = false;
            JOptionPane.showMessageDialog(this, "You have been logged out!");
        });

        setVisible(true);
    }

    public void setLoggedIn(boolean status) {
        this.loggedIn = status;
    }

    private void styleButton(JButton button, Color normalColor, Color hoverColor) {
        button.setMaximumSize(new Dimension(180, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBackground(normalColor);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(normalColor);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HomePage::new);
    }
}
