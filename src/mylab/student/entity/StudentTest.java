package mylab.student.entity;

import mylab.student.control.Student;

public class StudentTest {
	
	try {
		Student student = new Student();
		
		student.setStudentId("1");
		student.setName("김민수");
		student.setMajor("컴퓨터공학");
		student.setGrade(3);
		
	} catch (InvalidGradeException e) {
		System.err.println("Error 메시지: " + e.getMessage());
	}
}
