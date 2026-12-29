package com.jdbc.student;

public interface StudentDAOInterfce {

	public String insertStudent(Student s);
	public void getAllStudents();
	public String deleteStudentById(int id);
	public String getStudentById(int id);
	public String updateStudentById(int id,Student std);
	
	public void readAllStudents();
	public String insertStudentProcedure(Student s);
	public String getMarksById(int id);
	
}
