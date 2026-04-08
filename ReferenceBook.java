/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */



public class ReferenceBook extends Book {
    private String category;
    private int shelfNumber;
    
    public ReferenceBook(int bookId,String title,String author,int yearPublished, boolean isAvailable, String category, int shelfNumber){
        super(bookId,title,author,yearPublished,isAvailable);
        this.category = category;
        this.shelfNumber = shelfNumber;
    }
    
    
    public String getCategory(){ 
        return category; 
    }
    public void setCategory(String category){
        this.category = category;
    }
    public int getshelfNumber(){
        return shelfNumber;
    }
    public void setshelfNumber(int shelfNumber){
        this.shelfNumber = shelfNumber;
    }
    
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Category : " +category);
        System.out.println("Shelf Number : "+shelfNumber);
        System.out.println();
    }
}
