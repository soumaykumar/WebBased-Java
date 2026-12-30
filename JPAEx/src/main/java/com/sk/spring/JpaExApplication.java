
package com.sk.spring;

import java.util.List;
import java.util.Optional;

import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sk.spring.entities.Employee;
import com.sk.spring.repository.EmployeeRepository;

@SpringBootApplication
public class JpaExApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(JpaExApplication.class, args);

        EmployeeRepository er = context.getBean(EmployeeRepository.class);

        System.out.println(er);

        Employee e1 = new Employee();
        e1.setName("Meera");
        e1.setSalary(89797);

        Employee e2 = new Employee();
        e2.setName("Sita");
        e2.setSalary(768768);

        Employee e3 = new Employee();
        e3.setName("Rahul");
        e3.setSalary(657678);

        Employee e4 = new Employee();
        e4.setName("Mohit");
        e4.setSalary(686876);

        List<Employee> list = List.of(e1, e2, e3, e4);

        er.saveAll(list);

        // Find by ID
        Optional<Employee> opt = er.findById(2L);

        if (opt.isPresent()) {
            Employee emp = opt.get();
            System.out.println(emp);
        }

        // Update data
        Optional<Employee> opt1 = er.findById(2L);

        if (opt1.isPresent()) {
            Employee emp = opt1.get();
            emp.setName("Hemant");
            emp.setSalary(67868);
            er.save(emp);
            System.out.println(emp);
        }

        // Find All
        Iterable<Employee> all = er.findAll();

        all.forEach(emp1 -> System.out.println(emp1));

        // Delete Data
        er.deleteById(4L);

        // Custom Query
        Iterable<Employee> result = er.dataofemployee();

        result.forEach(emp1 -> System.out.println(emp1));
    }
}
