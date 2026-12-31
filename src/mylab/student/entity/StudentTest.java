package mylab.student.entity;

import mylab.student.control.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {

	public static void main(String[] args) {

		try {
			Student student = new Student();

			student.setStudentId("1");
			student.setName("김민수");
			student.setMajor("컴퓨터공학");
			student.setGrade(3);
			
			System.out.println(student.getName() + " / " + student.getMajor() + " / " + student.getGrade() + "학년");

			System.out.println("5학년으로 변경");
			
			student.setGrade(5);

		} catch (InvalidGradeException e) {
			System.err.println("Error 메시지: " + e.getMessage());
		}
	}
}