package model;

import java.util.Date;

public class Transaction {
    private int transactionId;
    private Member member;
    private BookItem bookItem;
    private Date issueDate;
    private Date returnDate;

    public Transaction(int id, Member member, BookItem bookItem) {
        this.transactionId = id;
        this.member = member;
        this.bookItem = bookItem;
        this.issueDate = new Date();
        this.returnDate = null;
    }

    public void markReturned() {
        this.returnDate = new Date();
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public Member getMember() {
        return member;
    }

    public BookItem getBookItem() {
        return bookItem;
    }
}