package com.ocs.stud.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ocs.stud.model.Student;
import com.ocs.stud.service.StudentService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/stud")
public class StudentController {

	private final StudentService studService;

	StudentController(StudentService studService) {
		this.studService = studService;
	}
	
	@GetMapping("/{id}")
	public Student getStudentInfo(@PathVariable Long id)
	{
		Student s = studService.getStudentInfo(id);
		return s;
	}
		
	@GetMapping("/all")
	public List<Student> getStudentDetails()
	{
		List<Student> list = studService.getStudentDetails();
		return list;
	}
	
	@PostMapping("/add")
	public boolean addStudent(@RequestBody Student s)
	{
		return studService.addStudent(s);
	}
		
	@PutMapping("/update")
	public Student updateStudent(@RequestBody Student s)
	{
		return  studService.updateStudent(s);
	}
	
	@DeleteMapping("/{ id}")
	public Boolean deleteStudent(@PathVariable Long id)
	{
		return  studService.deleteStudent(id);
	}
}
