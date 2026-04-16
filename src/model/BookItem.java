package model;


public class BookItem {
    private String barcode;
    private Book book;
    private boolean isAvailable;

    public BookItem(String barcode, Book book) {
        this.barcode = barcode;
        this.book = book;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void markIssued() {
        isAvailable = false;
    }

    public void markReturned() {
        isAvailable = true;
    }

    public Book getBook() {
        return book;
    }

    public String getBarcode() {
        return barcode;
    }
}
