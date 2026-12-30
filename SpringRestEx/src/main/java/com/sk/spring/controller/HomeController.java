package com.sk.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sk.spring.entities.Student;
import com.sk.spring.service.StudentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/stu")
public class HomeController {
	@Autowired
	private StudentService studentService;
	//send data to server
    //@ResponseBody= not required with RestController
	@RequestMapping("/path")
	public String requestMethodName(){
	return "this is my first rest application";
   }
   @GetMapping("/")
   public List<Student> getMethodName( ) {
       return (List<Student>) studentService.findAll();
       
   } 
   @PostMapping("/")
   public Student MethodName(@RequestBody Student student ) {
       return studentService.insert(student);
   } 
   @DeleteMapping("/{id}")
   public String remove(@PathVariable int id) {
	   studentService.deletebyId(id);
	   return "student deleted success";
   }
   
   @PutMapping("/")
   public Student putMethodName(@RequestBody Student student) {
	   return studentService.update(student);
   }
}
