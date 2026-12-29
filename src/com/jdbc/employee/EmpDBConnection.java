package com.jdbc.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmpDBConnection {

	public static Connection setConnection() throws SQLException{
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcdata","root","root");
	}
}
