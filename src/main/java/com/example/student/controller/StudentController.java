package com.example.student.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/restapi/v1/students")

public class StudentController {
	@Autowired
	private StudentService service;
	
	//Add student
	@PostMapping("/add")
	public Student addStudent(@RequestBody @Valid Student student) {
		return service.addStudent(student);
	}
	
	//Get all students
	@GetMapping("/all")
	public List<Student> getAllStudents() {
		return service.getAllStudents();
	}
	
	//Get student by id
	@GetMapping("/find/{id}")
	public Student getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
	

}
