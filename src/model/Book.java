package model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    public Book(int id,String name,String authorName){
        this.bookId=id;
        this.title=name;
        this.author=authorName;
    }
    public int getBookId(){
        return bookId;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
}
