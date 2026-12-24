package com.sk.SpringBook.annotations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Book {
	@Value("B101")
	String bookID;
	@Value("JungleBook")
	String bookName;
	@Value("Rudyard Kipling")
	String authorName;
	public String getBookID() {
		return bookID;
	}
	public void setBookID(String bookID) {
		this.bookID = bookID;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	@Override
	public String toString() {
		return "Book [bookID=" + bookID + ", bookName=" + bookName + ", authorName=" + authorName + "]";
	}
	@PostConstruct
	public void init() {
	   System.out.println("Book object is created"+ java.time.LocalDateTime.now());
	}
	@PreDestroy
	public void destroy() {
	  System.out.println("Book object is destroyed"+ java.time.LocalDateTime.now());
	}

}
