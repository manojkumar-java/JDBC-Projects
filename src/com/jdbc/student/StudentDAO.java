package com.jdbc.student;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;

import com.jdbc.utility.DBConnection;

public class StudentDAO implements StudentDAOInterfce{

	Connection con=null;
	String status="fail";
	
	public String insertStudent(Student st) {
		try {
			con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?)");
            ps.setInt(1, st.getStno());
            ps.setString(2,st.getStname());
            ps.setInt(3,st.getMarks());
            
            int n= ps.executeUpdate();
            if(n>0) {
            	 status="success";
           }
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public void getAllStudents() {
		try {
			con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from student");
            ResultSet rs= ps.executeQuery();
            
            while(rs.next()) {
            	System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
            }
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public String deleteStudentById(int id) {
		try {
			con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from student where stno=?");
			ps.setInt(1,id);
			
			int n=ps.executeUpdate();
			if(n>0) {
				status="success";
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
	public String getStudentById(int id) {
		try {
			con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from student where stno=?");
			ps.setInt(1,id);
			
			ResultSet rs=ps.executeQuery();
			int count=0;
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status="success";
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
	public String updateStudentById(int id,Student std) {
		try {
			con=DBConnection.getConnection();
			
			String status=getStudentById(id);
			if(status.equals("success")) {
	PreparedStatement ps=con.prepareStatement("update student set stno=?,stname=?,marks=? where stno=?");
				ps.setInt(1,std.getStno());
				ps.setString(2,std.getStname());
				ps.setInt(3, std.getMarks());
				ps.setInt(4,id);

				int n=ps.executeUpdate();
				if(n>0) {
					status="success";
				}
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
	public void readAllStudents() {
		try {
			con=DBConnection.getConnection();
			CallableStatement cs=con.prepareCall("call readAllStudents");
			ResultSet rs=cs.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public String insertStudentProcedure(Student s) {
		try {
			con=DBConnection.getConnection();
			CallableStatement cs=con.prepareCall("call insertStudent(?,?,?)");
			cs.setInt(1,s.getStno());
			cs.setString(2,s.getStname());
			cs.setInt(3,s.getMarks());
			int n=cs.executeUpdate();
			if(n>0)
				status="success";
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
	public String getMarksById(int id) {
		try {
			con=DBConnection.getConnection();
			CallableStatement cs=con.prepareCall("call getMarks(?,?)");
			cs.setInt(1,id);
			cs.registerOutParameter(2,Types.INTEGER);
			cs.execute();
			int marks=cs.getInt(2);
			System.out.println(marks);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return null;
	}
}
