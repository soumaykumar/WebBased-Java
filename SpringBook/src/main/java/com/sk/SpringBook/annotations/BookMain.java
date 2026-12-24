package com.sk.SpringBook.annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BookMain {

	public static void main(String args[]) {
		 ApplicationContext context = new ClassPathXmlApplicationContext(
				 "com/sk/SpringBook/setterdi/Bookconfig.xml");
		 Book b = (Book) context.getBean("b1");
		 System.out.println(b);	
		 Book b1 = (Book) context.getBean("b2");
		 System.out.println(b1);	
	}

}
