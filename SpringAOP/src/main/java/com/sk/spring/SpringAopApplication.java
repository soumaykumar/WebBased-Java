package com.sk.spring;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.sk.spring.entity.Account;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringAopApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =
		SpringApplication.run(SpringAopApplication.class, args);
		
	Account a = context.getBean(Account.class);
	System.out.println(a);
	a.deposit();
	a.checkBalance();
	System.out.println("We are calling setter method");
	a.setBranch("Pune");
	}
	

}
