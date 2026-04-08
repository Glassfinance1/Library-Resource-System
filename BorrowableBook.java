/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


public class BorrowableBook extends Book {
    private int borrowDuration;
    private boolean isBorrowed;

    public BorrowableBook(int bookId, String title, String author, int yearPublished, boolean isAvailable, int borrowDuration) {
        super(bookId, title, author, yearPublished, isAvailable);
        this.borrowDuration = borrowDuration;
        this.isBorrowed = false;
    }
    
    public int getborrowDuration(){
        return borrowDuration;
    }
    public void setborrowDuration(int borrowDuration){
        this.borrowDuration = borrowDuration;
    }
    public boolean getisBorrowed(){
        return isBorrowed;
    }
    public void setisBorrowed(boolean status){
        this.isBorrowed = status;
    }
    
    @Override
    public void displayInfo() { 
        super.displayInfo();
        System.out.println("Borrow Duration : " + borrowDuration + " days");
        System.out.println("Status: " + (isBorrowed ? "Borrowed" : "Available"));
        System.out.println();
        }
}