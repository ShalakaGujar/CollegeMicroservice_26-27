package com.ocs.stud.model;

public class Student {
	
	
	private Long studentId;
	private String studentName;
	private String email;
	private String password;
	private String role;
	
	
	public Student(Long studentId, String studentName, String email, String password, String role) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.email = email;
		this.password = password;
		this.role = role;
	}
	
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", email=" + email + ", password="
				+ password + ", role=" + role + "]";
	}
	 
	
}
