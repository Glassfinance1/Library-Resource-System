/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */



public class Book {

	int bookId;
	String title;
	String author;
	int yearPublished;
	boolean isAvailable;
	
	public Book(int bookId, String title, String author, int yearPublished, boolean isAvailable) {
	    this.bookId = bookId;
	    this.title = title;
	    this.author = author;
	    this.yearPublished = yearPublished;
	    this.isAvailable = isAvailable;
	}
	
	// Getter methods
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    
    public int getYearPublished() {
        return yearPublished;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }
    
    public void setAvailability(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
	
	
	public void displayInfo() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year Published: " + yearPublished);
        System.out.println("Availability: " + (isAvailable? "Available" : "Not Available"));
    }
	
}





