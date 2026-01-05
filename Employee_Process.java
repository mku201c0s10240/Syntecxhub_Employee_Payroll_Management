package employee_payroll_management;


import java.sql.*;
import java.util.*;

public class Employee_Process {
	
	Scanner sc=new Scanner(System.in);
	int empId;
	double basicSalary;
	
	
	public void addEmployee() {

	    String empSql = "INSERT INTO employee(name, designation, department, basic_salary) VALUES (?,?,?,?)";
	    String payrollSql = "INSERT INTO payroll(emp_id, hra, da, tax, net_salary) VALUES (?,?,?,?,?)";

	    Connection con = null;
	    PreparedStatement empPs = null;
	    PreparedStatement payPs = null;
	    ResultSet rs = null;

	    try {
	        con = Employee_Connection.empConnection();
	        con.setAutoCommit(false); // start transaction

	        empPs = con.prepareStatement(empSql, Statement.RETURN_GENERATED_KEYS);

	        System.out.println("Enter Employee Name:");
	        String name = sc.nextLine();

	        System.out.println("Enter Employee Designation:");
	        String designation = sc.nextLine();

	        System.out.println("Enter Employee Department:");
	        String department = sc.nextLine();

	        System.out.println("Enter Employee Basic Salary:");
	        double basicSalary = sc.nextDouble();
	        sc.nextLine(); // clear buffer

	        empPs.setString(1, name);
	        empPs.setString(2, designation);
	        empPs.setString(3, department);
	        empPs.setDouble(4, basicSalary);

	        int rows = empPs.executeUpdate();
	        if (rows == 0) {
	            throw new SQLException("Employee insert failed");
	        }

	        rs = empPs.getGeneratedKeys();
	        if (!rs.next()) {
	            throw new SQLException("Employee ID not generated");
	        }

	        int empId = rs.getInt(1);

	        //  Salary calculation
	        double hra = basicSalary * 0.20;
	        double da  = basicSalary * 0.10;
	        double tax = basicSalary * 0.05;
	        double netSalary = basicSalary + hra + da - tax;

	        payPs = con.prepareStatement(payrollSql);
	        payPs.setInt(1, empId);
	        payPs.setDouble(2, hra);
	        payPs.setDouble(3, da);
	        payPs.setDouble(4, tax);
	        payPs.setDouble(5, netSalary);

	        payPs.executeUpdate();

	        con.commit(); //  success
	        System.out.println("Employee & Payroll Added Successfully");

	    } catch (Exception e) {
	        try {
	            if (con != null) con.rollback(); //  rollback on failure
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }
	        e.printStackTrace();
	        System.out.println("Error While Adding Employee");

	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (empPs != null) empPs.close();
	            if (payPs != null) payPs.close();
	            if (con != null) con.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}



	
	

	
	public void updateEmployee() {
		String updateSql = "UPDATE employee SET basic_salary=? WHERE emp_id=?";
		
		try(Connection con=Employee_Connection.empConnection();
				PreparedStatement ps=con.prepareStatement(updateSql)){
			
			System.out.println("Enter Employee New Salary");
			ps.setDouble(1, sc.nextDouble());
			System.out.println("Enter Employee Id");
			 empId=sc.nextInt();
			ps.setInt(2, empId);
			ps.executeUpdate();
			System.out.println("Slary Updated Successfully");
			
		}catch(Exception e) {
			System.out.println("Error While Updating Employee");
		}
		
	}
	
	public void displayEmployee() {
		String sql="select * from employee";
		try(Connection con =Employee_Connection.empConnection();
				Statement s=con.createStatement();
				ResultSet rs=s.executeQuery(sql)){
			
			while(rs.next()) {
			
			System.out.println(rs.getInt("emp_id")+"  |  "+rs.getString("name")+"  |  "+rs.getString("designation")+"  |  "+
			rs.getString("department")+"  |  "+rs.getDouble("basic_salary"));
			}
			
		}catch(Exception e) {
			System.out.println("Error While Displaying Employee");
		}
	}
	
	public void PaySlip() {

	    String sql = "SELECT e.emp_id, e.name, e.basic_salary, " +
	                 "p.hra, p.da, p.tax, p.net_salary " +
	                 "FROM employee e " +
	                 "JOIN payroll p ON e.emp_id = p.emp_id " +
	                 "WHERE e.emp_id = ?";

	    try (Connection con = Employee_Connection.empConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        System.out.println("Enter Employee ID");
	        int empId = sc.nextInt();
	        ps.setInt(1, empId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            System.out.println("----- PAYSLIP -----");
	            System.out.println("Employee ID   : " + rs.getInt("emp_id"));
	            System.out.println("Employee Name : " + rs.getString("name"));
	            System.out.println("Basic Salary  : " + rs.getDouble("basic_salary"));
	            System.out.println("HRA           : " + rs.getDouble("hra"));
	            System.out.println("DA            : " + rs.getDouble("da"));
	            System.out.println("Tax           : " + rs.getDouble("tax"));
	            System.out.println("Net Salary    : " + rs.getDouble("net_salary"));
	        } else {
	            System.out.println("Employee not found!");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("Error While Displaying Payslip");
	    }
	}

	}
	

	
	
	

	
	



