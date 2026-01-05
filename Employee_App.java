package employee_payroll_management;

import java.util.*;

public class Employee_App {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Employee_Process ep=new Employee_Process();
		
		while(true) {
			
			heater("        ...EMPLOYEE PAYROLL MANAGEMENT...");
			System.out.println("1. Add Employee");
			System.out.println("2. Update Employee");
			System.out.println("3. Employee Pay Slip");
			System.out.println("4. Display Employee");
			System.out.println("5. Exist");
			System.out.println("\nChoose Any Option");
			int ch=sc.nextInt();
			switch(ch) {
			case 1:ep.addEmployee();
			break;
			case 2:ep.updateEmployee();
			break;
			case 3:ep.PaySlip();
			break;
			case 4:ep.displayEmployee();
			break;
			case 5:System.out.println("Thank You");
			return;
			default:System.out.println("Invalid Choice..");
			break;
			}
		}
				

	}

	public static void heater(String text) {
		System.out.println("===================================================");
		System.out.println(text);
		System.out.println("===================================================");
	}
}
