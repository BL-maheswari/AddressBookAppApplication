package com.bridgelabz.springboot.addressbook.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
public class ResponseDTO {
	
	private String bookName;
	private String bookAuthor;
	private String bookGenere;
	private int bookPrice;

	public ResponseDTO(String bookName, String bookAuthor, String bookGenere, int bookPrice) {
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
