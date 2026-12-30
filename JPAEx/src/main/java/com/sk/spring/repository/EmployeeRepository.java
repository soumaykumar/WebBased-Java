package com.sk.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.sk.spring.entities.Employee;

public interface EmployeeRepository extends CrudRepository<Employee,Long>{
      
	public Iterable<Employee> getByName(String name);
	
	@Query(value="select * from Employee",nativeQuery= true)
	public List<Employee> dataofemployee();
	
}
