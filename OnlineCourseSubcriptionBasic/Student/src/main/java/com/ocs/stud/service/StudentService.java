package com.ocs.stud.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ocs.stud.model.Student;

@Service
public class StudentService {

	private List<Student> list;
	
	public StudentService()
	{
		list = new ArrayList<Student>();
	}
	public Student getStudentInfo(Long id) {
		// TODO Auto-generated method stub
		Student obj = null;
		
		for (Student s  : list){
			if (s.getStudentId() == id)
				obj = s;
		}
		return obj;
	}
	public List<Student> getStudentDetails() {
		// TODO Auto-generated method stub
		return list;
	}
	public boolean addStudent(Student s) {
		// TODO Auto-generated method stub
		return list.add(s);		
	}
	public Student updateStudent(Student s) {
		// TODO Auto-generated method stub
		
		Student obj = getStudentInfo(s.getStudentId());
		if(obj != null) {
			obj.setEmail(s.getEmail());
			obj.setPassword(s.getPassword());
			obj.setRole(s.getRole());
			obj.setStudentName(s.getStudentName());
		}
		return obj;
	}
	public Boolean deleteStudent(Long id) {
		// TODO Auto-generated method stub
		Student obj =getStudentInfo(id);
		
		return list.remove(obj);
	}
	
	
	

}
