package com.cdac.Springboot.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.Springboot.entities.Student;
import com.cdac.Springboot.repo.StudentRepository;

@Service
public class StudentServiceImple implements StudentService {

	final StudentRepository studentRepository;
	
	public StudentServiceImple(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}

	@Override
	public Student insert(Student e) {
		// TODO Auto-generated method stub
		return studentRepository.save(e);
	}

	@Override
	public Iterable<Student> findAll() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public Student getbyId(int id) {
		Optional<Student> opt = studentRepository.findById(id);
		// TODO Auto-generated method stub
		return opt.isPresent()?opt.get():null;
	}

	@Override
	public void deletebyId(int id) {
		studentRepository.deleteById(id);
		// TODO Auto-generated method stub
		
	}
	@Override
	public Student update(Student s) {
	    Optional<Student> opt =
	            studentRepository.findById(s.getStudentId());
	    if(opt.isPresent()) {
	        Student s2 = opt.get();
	        s2.setCourse(s.getCourse());
	        s2.setName(s.getName());
	        return studentRepository.save(s2);
	    }
	    return null;
	}

}
