package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import db.DBConnection;
import model.Employee;

public class EmployeeDAO {
    
    // Insert
    public static boolean insert(Employee emp) {
        try (Connection c = DBConnection.getConnection()) {
            PreparedStatement p = c.prepareStatement("INSERT INTO employee VALUES(?,?,?,?)");
            p.setInt(1, emp.getEmp_id());
            p.setString(2, emp.getEmp_name());
            p.setString(3, emp.getEmp_dept());
            p.setFloat(4, emp.getSalary());

            return p.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Update
    public static boolean update(int emp_id, String field, String newValue) {
        try (Connection c = DBConnection.getConnection()) {
            PreparedStatement p = null;

            switch (field) {
                case "Name":
                    p = c.prepareStatement("UPDATE employee SET emp_name = ? WHERE emp_id = ?");
                    p.setString(1, newValue);
                    p.setInt(2, emp_id);
                    break;
                case "Department":
                    p = c.prepareStatement("UPDATE employee SET emp_dept = ? WHERE emp_id = ?");
                    p.setString(1, newValue);
                    p.setInt(2, emp_id);
                    break;
                case "Salary":
                    p = c.prepareStatement("UPDATE employee SET salary = ? WHERE emp_id = ?");
                    p.setFloat(1, Float.parseFloat(newValue));
                    p.setInt(2, emp_id);
                    break;
            }
            
            return p.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Delete
    public static boolean delete(int emp_id) {
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement()) {
            
            return s.executeUpdate("DELETE FROM employee WHERE emp_id = " + emp_id) > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Fetch (optional - for showing employee data later)
    public static Employee getEmployee(int emp_id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM employee WHERE emp_id = ?")) {
            
            p.setInt(1, emp_id);
            ResultSet rs = p.executeQuery();
            
            if (rs.next()) {
                return new Employee(rs.getInt("emp_id"),
                                    rs.getString("emp_name"),
                                    rs.getString("emp_dept"),
                                    rs.getFloat("salary"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

	}
