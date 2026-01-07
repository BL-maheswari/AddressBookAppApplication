package com.bridgelabz.springboot.addressbook.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
public class BookRequestDTO {
	private String bookName;
    private String bookAuthor;
    private String bookGenere;
    private  int bookPrice;
    
    
	public BookRequestDTO(String bookName, String bookAuthor, String bookGenere, int bookPrice) {
		super();
		this.bookName = bookName;
		this.bookAuthor = bookAuthor;
		this.bookGenere = bookGenere;
		this.bookPrice = bookPrice;
	}
	
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getBookAuthor() {
		return bookAuthor;
	}
	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}
	public String getBookGenere() {
		return bookGenere;
	}
	public void setBookGenere(String bookGenere) {
		this.bookGenere = bookGenere;
	}
	public int getBookPrice() {
		return bookPrice;
	}
	public void setBookPrice(int bookPrice) {
		this.bookPrice = bookPrice;
	}
    
    

}
