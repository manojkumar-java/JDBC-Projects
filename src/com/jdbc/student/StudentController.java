package com.jdbc.student;

public class StudentController {

	public static void main(String[] args) {
		
      Student s= new Student();
      s.setStno(6);
      s.setStname("Hari");
      s.setMarks(96);
      
      StudentDAO sd = new StudentDAO();
      
//      String status=sd.insertStudent(s);
//      if(status=="success") {
//    	    System.out.println("Row Inserted Successfully");
//      }
//      else {
//    	    System.out.println("Something went wrong");
//      }
//      sd.getAllStudents();
//      sd.deleteStudentById(6);
//      sd.getStudentById(6);
//      sd.updateStudentById(5,s);
      
//      String stat=sd.insertStudentProcedure(s);
//      if(stat=="success") {
//  	    System.out.println("Row Inserted Successfully");
//    }
//    else {
//  	    System.out.println("Something went wrong");
//    }
//      sd.readAllStudents();
      sd.getMarksById(1);
	}
}
