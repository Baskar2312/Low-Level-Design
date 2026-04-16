import model.Book;
import model.BookItem;
import model.Member;
import repository.BookRepository;
import repository.MemberRepository;
import repository.TransactionRepository;
import service.LibraryService;

public class Main{
    public static void main(String[] args) {
        BookRepository bookRepo = new BookRepository();
        MemberRepository memberRepo = new MemberRepository();
        TransactionRepository transactionRepo = new TransactionRepository();
        Book book1 = new Book(1, "Java Basics", "Author A");

        BookItem item1 = new BookItem("B1", book1);
        BookItem item2 = new BookItem("B2", book1);

        bookRepo.addBookItem(item1);
        bookRepo.addBookItem(item2);

        Member m1 = new Member(1, "Alice");
        Member m2 = new Member(2, "Bob");

        memberRepo.addMember(m1);
        memberRepo.addMember(m2);
        LibraryService service = new LibraryService(
                bookRepo,
                memberRepo,
                transactionRepo
        );
        service.issueBook(1, 1); // Alice borrows book
        service.issueBook(1, 1); // Alice borrows second copy
// This should fail (limit reached)
//        service.issueBook(2, 1);
        service.returnBook("B1");
    }
}
