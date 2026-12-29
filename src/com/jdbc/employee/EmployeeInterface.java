package com.jdbc.employee;

public interface EmployeeInterface {

	void insertEmployee(Employee e);
	void getAllEmployees();
	void updateEmployee(int getId,int id,String name,double salary);
	void deleteEmployee(int id);
	void getEmployeeById(int id);
}
