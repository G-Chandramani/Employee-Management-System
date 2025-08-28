package ui;

import javax.swing.*;

import db.DBConnection;

import java.awt.*;
import java.sql.*;

public class login {

    private JFrame jf;
    private HomePage parent;

    public login(HomePage parentFrame) {
        this.parent = parentFrame;

        jf = new JFrame("Employee Login");
        jf.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        jf.setSize(500, 300);
        jf.setLocationRelativeTo(null);
        jf.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel ulabel = new JLabel("Username: ");
        ulabel.setBounds(50, 50, 80, 30);
        ulabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel plabel = new JLabel("Password: ");
        plabel.setBounds(50, 85, 80, 30);
        plabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextField user = new JTextField();
        user.setBounds(140, 50, 200, 30);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(140, 85, 200, 30);

        JButton loginBtn = new JButton("LOG IN");
        loginBtn.setBounds(140, 125, 90, 30);
        loginBtn.setBackground(new Color(59, 130, 246));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton signupBtn = new JButton("SIGN UP");
        signupBtn.setBounds(250, 125, 90, 30);
        signupBtn.setBackground(new Color(34, 197, 94));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Login action
        loginBtn.addActionListener(e -> {
            String usernm = user.getText();
            String passwrd = new String(pass.getPassword());
            if (checklogin(usernm, passwrd)) {
                JOptionPane.showMessageDialog(jf, "✅ Login successful!");
                parent.setLoggedIn(true); // Update HomePage login state
                jf.dispose(); // Close login frame automatically
            } else {
                JOptionPane.showMessageDialog(jf, "❌ Login Failed! Check Username and Password.");
            }
        });

        // Signup action
        signupBtn.addActionListener(e -> SignupForm());

        jf.add(ulabel);
        jf.add(user);
        jf.add(plabel);
        jf.add(pass);
        jf.add(loginBtn);
        jf.add(signupBtn);

        jf.setLayout(null);
        jf.setVisible(true);
    }

    // Check credentials from database
    public boolean checklogin(String usernm, String passwrd) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DBConnection.getConnection();
            String sel = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = c.prepareStatement(sel);
            ps.setString(1, usernm);
            ps.setString(2, passwrd);
            ResultSet rs = ps.executeQuery();

            boolean valid = rs.next();
            rs.close();
            ps.close();
            c.close();
            return valid;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SignUp form
    public static void SignupForm() {
        JFrame jf2 = new JFrame("Employee SignUp");
        jf2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        jf2.setSize(400, 300);
        jf2.setLocationRelativeTo(null);
        jf2.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel name = new JLabel("Enter Name: ");
        name.setBounds(50, 50, 125, 30);
        name.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextField uname = new JTextField();
        uname.setBounds(170, 50, 200, 30);

        JLabel ulabel = new JLabel("Enter Username: ");
        ulabel.setBounds(50, 85, 125, 30);
        ulabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextField usern = new JTextField();
        usern.setBounds(170, 85, 200, 30);

        JLabel plabel = new JLabel("Enter Password: ");
        plabel.setBounds(50, 120, 125, 30);
        plabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPasswordField passw = new JPasswordField();
        passw.setBounds(170, 120, 200, 30);

        JButton register = new JButton("Register");
        register.setBounds(170, 155, 90, 30);
        register.setBackground(new Color(34, 197, 94));
        register.setForeground(Color.WHITE);

        JButton log = new JButton("Login");
        log.setBounds(270, 155, 90, 30);
        log.setBackground(new Color(59, 130, 246));
        log.setForeground(Color.WHITE);

        // Register action
        register.addActionListener(e -> {
            try {
                String Name = uname.getText();
                String username = usern.getText();
                String password = new String(passw.getPassword());

                if (Name.isEmpty() || username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(jf2, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection c = DBConnection.getConnection();

                PreparedStatement check = c.prepareStatement("SELECT * FROM users WHERE username = ?");
                check.setString(1, username);
                ResultSet rs = check.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(jf2, "❌ Username already exists!");
                    rs.close();
                    check.close();
                    c.close();
                    return;
                }
                rs.close();
                check.close();

                PreparedStatement p = c.prepareStatement("INSERT INTO users (name, username, password) VALUES (?, ?, ?)");
                p.setString(1, Name);
                p.setString(2, username);
                p.setString(3, password);
                p.executeUpdate();
                p.close();
                c.close();

                JOptionPane.showMessageDialog(jf2, "✅ Registered Successfully! You can login now.");
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });

        log.addActionListener(e -> {
            jf2.dispose();
            new login(new HomePage());
        });

        jf2.add(name);
        jf2.add(uname);
        jf2.add(ulabel);
        jf2.add(usern);
        jf2.add(plabel);
        jf2.add(passw);
        jf2.add(register);
        jf2.add(log);

        jf2.setLayout(null);
        jf2.setVisible(true);
    }

    public static void main(String[] args) {
        new login(new HomePage());
    }
}
