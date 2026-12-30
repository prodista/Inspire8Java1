package mylab.student.exception;

public class InvalidGradeException extends Exception {
	
	private int grade;

	public InvalidGradeException(String errorMessage, int grade) {
		super(errorMessage);
		this.grade = grade;
	}
}
