package com.jdbc.employee;

import java.util.Scanner;

public class EmpController {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		EmployeeDAO dao=new EmployeeDAO();
		while(true) {
			System.out.println("\n===== Employee Management System =====");
			System.out.println("1.Insert Employee");
			System.out.println("2.Display All Employees");
			System.out.println("3.Update Employee");
			System.out.println("4.Delete Employee");
			System.out.println("5.Display An Employee By Id");
			System.out.println("6.Exit");
			
			System.out.println("Enter Your Choice:");
			int choice=sc.nextInt();
			
			try {
				switch (choice) {
				case 1 : System.out.println("Enter Employee Id:");
				         int no=sc.nextInt();
				         System.out.println("Enter Employee Name:");
				         String name=sc.next();
				         System.out.println("Enter Employee Salary:");
				         double salary=sc.nextDouble();
				         Employee emp=new Employee(no, name, salary);
				         dao.insertEmployee(emp);
				         break;
				         
				case 2 : dao.getAllEmployees();
				         break;
				         
				case 3 : System.out.println("Enter Employee Id to Update:");
				         int id=sc.nextInt();
				         System.out.println("Enter New Id:");
				         int newId=sc.nextInt();
				         System.out.println("Enter New Name:");
				         String newName=sc.next();
				         System.out.println("Enter New Salary:");
				         double newSalary=sc.nextInt();
				         dao.updateEmployee(id,newId,newName,newSalary);
				         break;
				         
				case 4 : System.out.println("Enter Employee Id to Delete:");
				         int delId=sc.nextInt();
				         dao.deleteEmployee(delId);
				         break;
				         
				case 5 : System.out.println("Enter Employee Id to Get Details:");
				         int getId=sc.nextInt();
				         dao.getEmployeeById(getId);
				         break;
				         
				case 6 : System.out.println("Application Closed");  
				         sc.close();
				         return;
				         
			   default : System.out.println("Invalid Choice");          
				}
			}
			catch(Exception e) {
				System.out.println("Database Error:"+e.getMessage());
			}
		}
	}
}
