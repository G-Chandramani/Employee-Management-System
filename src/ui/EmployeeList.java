package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;
import java.util.Vector;
import db.DBConnection;

@SuppressWarnings("serial")
public class EmployeeList extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public EmployeeList() {
        setTitle("Employee Details");
        setSize(700, 450);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245)); 

        // ---------- Table ----------
        String[] columns = {"ID", "Name", "Department", "Salary"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model); 

        // Table styling
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.setGridColor(new Color(220, 220, 220));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(59, 130, 246)); // blue
        table.setSelectionForeground(Color.WHITE);

        // Table header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(new Color(30, 30, 30));
        header.setForeground(Color.WHITE);
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // ---------- Refresh Button ----------
        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshBtn.setBackground(new Color(0, 191, 165)); // teal
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        refreshBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // hover effect
        refreshBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                refreshBtn.setBackground(new Color(0, 150, 130));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                refreshBtn.setBackground(new Color(0, 191, 165));
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(refreshBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load data initially
        loadData();
        refreshBtn.addActionListener(e -> loadData());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadData() {
        model.setRowCount(0); // clear old data
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM employee")) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("emp_id"));
                row.add(rs.getString("emp_name"));
                row.add(rs.getString("emp_dept"));
                row.add(rs.getFloat("salary"));
                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "⚠ Error loading data!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EmployeeList::new);
    }
}
