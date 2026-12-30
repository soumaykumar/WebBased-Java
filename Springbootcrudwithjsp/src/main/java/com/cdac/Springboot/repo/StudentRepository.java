package com.cdac.Springboot.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cdac.Springboot.entities.Student;


@Repository
public interface StudentRepository extends CrudRepository<Student, Integer>{

}
