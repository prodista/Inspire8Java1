package mylab.student.control;

import workshop.account.exception.InsufficientBalanceException;
//dasasdasdas
public class Student {
	// 학번
	private String studentId;
	// 이름
	private String name;
	// 전공
	private String major;
	// 학년
	private int grade;

	public Student() {
	}

	// 생성자 초기화 (constructor initialization)
	public Student(String studentId, String name, String major, int grade) {
		this.studentId = studentId;
		this.name = name;
		this.major = major;
		this.grade = grade;
	}
	
	// getter, setter method 선언
	public String getStudentId() {
		return studentId;
	}
	
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getMajor() {
		return major;
	}
	
	public void setMajor(String major) {
		this.major = major;
	}
	
	public int getGrade() {
		return grade;
	}
	
	public void setGrade(int grade) throws InvalidGradeException {
		this.grade = grade;
		if (grade > 4) {
			throw new InvalidGradeException("Error: 학년은 1~4 사이여야 합니다.");
		}
	}
}
