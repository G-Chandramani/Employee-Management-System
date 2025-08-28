# Employee Management System 🏢  

A **Java Swing + MySQL** based desktop application to manage employees efficiently.  
The system includes **secure login authentication**, ensuring that only authorized users can access the system.  

---

## 🚀 Features  

### 🔐 User Authentication  
- Secure login system – no access without valid credentials.  

### 👨‍💼 Employee Management (CRUD Operations)  
- Add new employees  
- Update employee details  
- Delete employees  

### 📋 View All Employees  
- Display all employees in a clean, tabular format  

---

## 🛠 Tech Stack  
- **Java (Swing)** – GUI development  
- **JDBC** – Database connectivity  
- **MySQL** – Backend database  

---

## 📸 Screenshots  
<img width="1916" height="1011" alt="Screenshot 2025-08-28 140920" src="https://github.com/user-attachments/assets/cbde5b69-eed7-40e0-a137-b419307a111e" />  
<img width="1902" height="808" alt="Screenshot 2025-08-28 140942" src="https://github.com/user-attachments/assets/b159d503-19fa-4a89-b973-bbff31d8aed2" />  
<img width="1893" height="974" alt="Screenshot 2025-08-28 141014" src="https://github.com/user-attachments/assets/231b4b41-bb8e-474d-888c-0452059daed4" />  
<img width="1904" height="987" alt="Screenshot 2025-08-28 141032" src="https://github.com/user-attachments/assets/e6ec615c-a75f-4c4c-9a17-3358c536c785" />  

---

## ⚙️ How to Run  

1. **Clone the repository**  
   ```bash
   git clone https://github.com/your-username/employee-management-system.git
2. **Import Database into MySQL**
   ```sql
   CREATE DATABASE ems;
   USE ems;
3. **Tables Needed**
   - users
        - name
        - username
        - password
   - employee
        -  emp_id
        -  emp_name
        -  emp_dept
        -  salary 

4. **Update DB Connection in Java Code**
Go to your DB connection code and update credentials as per your MySQL setup:
   ```java
   Connection con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/ems", "root", "your_password");

5. **Compile the Project**
   ```bash
   javac -cp .;mysql-connector-java.jar ui/HomePage.java

6. **Run the Project**
   ```bash
   java -cp .;mysql-connector-java.jar ui/HomePage

---
📌 Future Enhancements
Role-based access (Admin/User)

Export employee data to Excel/PDF

Improved UI/UX with modern components

✨ Author
Chandramani Gajbhare

yaml
Copy code

---
