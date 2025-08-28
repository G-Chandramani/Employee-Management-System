package model;

public class Employee {
    private int emp_id;
    private String emp_name;
    private String emp_dept;
    private float salary;

    // constructor
    public Employee(int emp_id, String emp_name, String emp_dept, float salary) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.emp_dept = emp_dept;
        this.salary = salary;
    }

    // getters and setters
    public int getEmp_id() { return emp_id; }
    public void setEmp_id(int emp_id) { this.emp_id = emp_id; }

    public String getEmp_name() { return emp_name; }
    public void setEmp_name(String emp_name) { this.emp_name = emp_name; }

    public String getEmp_dept() { return emp_dept; }
    public void setEmp_dept(String emp_dept) { this.emp_dept = emp_dept; }

    public float getSalary() { return salary; }
    public void setSalary(float salary) { this.salary = salary; }
}
