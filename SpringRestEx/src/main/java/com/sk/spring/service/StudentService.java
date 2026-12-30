package com.sk.spring.service;

import com.sk.spring.entities.Student;

public interface StudentService {
	
	public Student insert(Student e);
	public Iterable<Student> findAll();
	public Student getbyId(int id);
	public void deletebyId(int id);
	public Student update(Student s);
}
