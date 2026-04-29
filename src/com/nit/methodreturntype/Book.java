package com.nit.methodreturntype;

import java.time.LocalDate;
import java.util.Scanner;

public class Book {

	private String bookTitle;
	private String bookAuthor;
	private LocalDate date;
	static Scanner sc = new Scanner(System.in);

	public Book(String bookTitle, String bookAuthor, LocalDate date) {
		super();
		this.bookTitle = bookTitle;
		this.bookAuthor = bookAuthor;
		this.date = date;
	}

	public static Book getBookObjects() {
		System.out.print("Enter BookTitle :");
		String bookTitle = sc.next();
		System.out.print("Enter BookAuthor :");
		String bookAuthor = sc.next();
		LocalDate date = LocalDate.now();
		return new Book(bookTitle, bookAuthor, date);

	}

	@Override
	public String toString() {
		return "Book [bookTitle=" + bookTitle + ", bookAuthor=" + bookAuthor + ", date=" + date + "]";
	}

	public static void main(String[] args) {
		System.out.print("How many objects you want??");
		int count = sc.nextInt();

		for (int i = 1; i <= count; i++) {
			Book b = Book.getBookObjects();
			System.out.println(b);
		}

	}

}
