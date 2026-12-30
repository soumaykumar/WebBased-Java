package com.sk.spring.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.sk.spring.entities.Student;


@Repository
public interface StudentRepository extends CrudRepository<Student, Integer>{

}
