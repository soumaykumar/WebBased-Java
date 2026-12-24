package com.sk.SpringBook.setterdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BookMain {

	public static void main(String args[]) {
		 ApplicationContext context = new ClassPathXmlApplicationContext(
				 "com/sk/SpringBook/setterdi/Bookconfig.xml");
		 Book b1 = (Book) context.getBean(Book.class);
		 System.out.println(b1);
		 Book b2 = (Book) context.getBean("b1");
		 System.out.println(b2);
		 
	}

}
