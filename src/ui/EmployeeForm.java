package ui;

import javax.swing.*;
import java.awt.*;
import dao.EmployeeDAO;
import model.Employee;

public class EmployeeForm {

    JFrame jf;
    JTextField empIdField, empNameField, empDeptField, salaryField;
    JButton insertBtn, updateBtn, deleteBtn;

    public EmployeeForm() {
        jf = new JFrame("Employee Manage");
        jf.setSize(400, 400);
        jf.getContentPane().setBackground(new Color(245, 245, 245));
        jf.setLayout(null);
        jf.setLocationRelativeTo(null);
        jf.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Labels
        JLabel jl = new JLabel("Enter Emp_ID: ");
        jl.setBounds(50, 50, 150, 30);
        jf.add(jl);

        empIdField = new JTextField();
        empIdField.setBounds(180, 50, 150, 30);
        jf.add(empIdField);

        JLabel jl2 = new JLabel("Enter Emp_Name: ");
        jl2.setBounds(50, 100, 150, 30);
        jf.add(jl2);

        empNameField = new JTextField();
        empNameField.setBounds(180, 100, 150, 30);
        jf.add(empNameField);

        JLabel jl3 = new JLabel("Enter Department: ");
        jl3.setBounds(50, 150, 150, 30);
        jf.add(jl3);

        empDeptField = new JTextField();
        empDeptField.setBounds(180, 150, 150, 30);
        jf.add(empDeptField);

        JLabel jl4 = new JLabel("Enter Salary: ");
        jl4.setBounds(50, 200, 150, 30);
        jf.add(jl4);

        salaryField = new JTextField();
        salaryField.setBounds(180, 200, 150, 30);
        jf.add(salaryField);

        // Buttons
        insertBtn = new JButton("Insert");
        insertBtn.setBounds(50, 250, 80, 25);
        insertBtn.setBackground(Color.GREEN);
        jf.add(insertBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(150, 250, 80, 25);
        updateBtn.setBackground(Color.CYAN);
        jf.add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(250, 250, 80, 25);
        deleteBtn.setBackground(Color.RED);
        jf.add(deleteBtn);

        // Insert Action
        insertBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(empIdField.getText());
                String name = empNameField.getText();
                String dept = empDeptField.getText();
                float sal = Float.parseFloat(salaryField.getText());
                Employee emp = new Employee(id, name, dept, sal);
                if (EmployeeDAO.insert(emp)) {
                    JOptionPane.showMessageDialog(jf, "Employee Added to database");
                } else {
                    JOptionPane.showMessageDialog(jf, "Insert Failed");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(jf, "Error: " + ex.getMessage());
            }
        });

        // Update Action (opens new JFrame)
        updateBtn.addActionListener(e -> openUpdateForm());

        // Delete Action (opens new JFrame)
        deleteBtn.addActionListener(e -> openDeleteForm());

        jf.setVisible(true);
    }

    // OPEN UPDATE FORM
    public void openUpdateForm() {
        JFrame updateFrame = new JFrame("Update Employee");
        updateFrame.setSize(400, 300);
        updateFrame.setLayout(null);
        updateFrame.setLocationRelativeTo(null);
        updateFrame.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel l1 = new JLabel("Enter Emp_ID: ");
        l1.setBounds(30, 30, 120, 25);
        JTextField idField = new JTextField();
        idField.setBounds(150, 30, 150, 25);

        JLabel l2 = new JLabel("Choose Field:");
        l2.setBounds(30, 70, 120, 25);
        String[] choices = {"Name", "Department", "Salary"};
        JComboBox<String> choiceBox = new JComboBox<>(choices);
        choiceBox.setBounds(150, 70, 150, 25);

        JLabel l3 = new JLabel("New Value:");
        l3.setBounds(30, 110, 120, 25);
        JTextField valueField = new JTextField();
        valueField.setBounds(150, 110, 150, 25);

        JButton updtBtn = new JButton("UPDATE RECORD");
        updtBtn.setBounds(100, 160, 150, 30);
        updtBtn.setBackground(Color.CYAN);

        updtBtn.addActionListener(e -> {
            try {
                int emp_id = Integer.parseInt(idField.getText());
                String field = choiceBox.getSelectedItem().toString();
                String newValue = valueField.getText();

                boolean success = EmployeeDAO.update(emp_id, field, newValue);
                if (success) {
                    JOptionPane.showMessageDialog(updateFrame, "Record Updated Successfully!");
                    updateFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(updateFrame, "No Record Found with Emp_ID: " + emp_id);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(updateFrame, "Error: " + ex.getMessage());
            }
        });

        updateFrame.add(l1); updateFrame.add(idField);
        updateFrame.add(l2); updateFrame.add(choiceBox);
        updateFrame.add(l3); updateFrame.add(valueField);
        updateFrame.add(updtBtn);

        updateFrame.setVisible(true);
    }

    // OPEN DELETE FORM
    public void openDeleteForm() {
        JFrame deleteFrame = new JFrame("Delete Employee");
        deleteFrame.setSize(400, 200);
        deleteFrame.setLayout(null);
        deleteFrame.setLocationRelativeTo(null);
        deleteFrame.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel l1 = new JLabel("Enter Emp_ID: ");
        l1.setBounds(30, 30, 120, 25);
        JTextField idField = new JTextField();
        idField.setBounds(150, 30, 150, 25);

        JButton delBtn = new JButton("Delete");
        delBtn.setBounds(150, 80, 80, 25);
        delBtn.setBackground(Color.RED);

        delBtn.addActionListener(e -> {
            try {
                int emp_id = Integer.parseInt(idField.getText());
                boolean success = EmployeeDAO.delete(emp_id);
                if (success) {
                    JOptionPane.showMessageDialog(deleteFrame, "Record Deleted Successfully!");
                    deleteFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(deleteFrame, "No Record Found with Emp_ID: " + emp_id);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(deleteFrame, "Error: " + ex.getMessage());
            }
        });

        deleteFrame.add(l1); deleteFrame.add(idField); deleteFrame.add(delBtn);
        deleteFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new EmployeeForm();
    }
}
