package com.jdbc.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO implements EmployeeInterface{
	
	@Override
	public void insertEmployee(Employee e) {
		try {
			Connection con=EmpDBConnection.setConnection();
			PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?)");
			ps.setInt(1,e.getId());
			ps.setString(2,e.getName());
			ps.setDouble(3,e.getSalary());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println(n+":row inserted successfully");
			}
			else {
				System.out.println("Something went wrong");
			}
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}

	@Override
	public void getAllEmployees() {
		try {
			Connection con=EmpDBConnection.setConnection();
			PreparedStatement ps=con.prepareStatement("select * from employee");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("Employee No:"+rs.getInt("id"));
				System.out.println("Employee Name:"+rs.getString("name"));
				System.out.println("Employee Salary:"+rs.getDouble("salary"));
				System.out.println("-----------------------");
			}
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}

	@Override
	public void updateEmployee(int getId,int id,String name,double salary) {
		try {
			Connection con=EmpDBConnection.setConnection();
			PreparedStatement ps=con.prepareStatement("update employee set id=?,name=?,salary=? where id=?");
			ps.setInt(1,id);
			ps.setString(2,name);
			ps.setDouble(3,salary);
			ps.setInt(4,getId);
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("Employee Updated Successfully");
				System.out.println(n+":row(s) affected");
			}
			else {
				System.out.println("Something went wrong");
			}
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}

	@Override
	public void deleteEmployee(int id) {
		try {
			Connection con=EmpDBConnection.setConnection();
			PreparedStatement ps=con.prepareStatement("delete from employee where id=?");
			ps.setInt(1,id);
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println("Employee Deleted Successfully");
				System.out.println(n+":row(s) affected");
			}
			else {
				System.out.println("Something went wrong");
			}
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}

	@Override
	public void getEmployeeById(int id) {
		try {
			Connection con=EmpDBConnection.setConnection();
			PreparedStatement ps=con.prepareStatement("select * from employee where id=?");
			ps.setInt(1,id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("Employee No:"+rs.getInt("id"));
				System.out.println("Employee Name:"+rs.getString("name"));
				System.out.println("Employee Salary:"+rs.getDouble("salary"));
			}
			else
				System.out.println("No Employee Record Found");
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}
}
