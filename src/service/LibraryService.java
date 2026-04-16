package service;

import model.BookItem;
import model.Member;
import model.Transaction;
import repository.BookRepository;
import repository.MemberRepository;
import repository.TransactionRepository;

import java.util.List;

public class LibraryService {

    private BookRepository bookRepo;
    private MemberRepository memberRepo;
    private TransactionRepository transactionRepo;

    private int transactionCounter = 1;

    public LibraryService(BookRepository bookRepo,
                          MemberRepository memberRepo,
                          TransactionRepository transactionRepo) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.transactionRepo = transactionRepo;
    }

    public void issueBook(int memberId, int bookId) {

        Member member = memberRepo.findById(memberId);
        if (member == null) {
            throw new RuntimeException("Member not found");
        }

        List<Transaction> active = transactionRepo.findActiveByMemberId(memberId);
        if (active.size() >= 2) {
            throw new RuntimeException("Member has reached max borrowing limit");
        }

        List<BookItem> available = bookRepo.findAvailableByBookId(bookId);
        if (available.isEmpty()) {
            throw new RuntimeException("Book not available");
        }

        BookItem item = available.get(0);
        item.markIssued();
        Transaction t = new Transaction(transactionCounter++, member, item);
        transactionRepo.addTransaction(t);
        System.out.println("Book Issued Successfully");
    }
    public void returnBook(String barcode) {

        Transaction t = transactionRepo.findActiveByBarcode(barcode);

        if (t == null) {
            throw new RuntimeException("No active transaction found for this book");
        }
        BookItem item = t.getBookItem();
        item.markReturned();
        t.markReturned();
        System.out.println("Mark Returned Successfully");

        // Note: In real system, ensure atomicity (rollback if failure occurs)
    }
}