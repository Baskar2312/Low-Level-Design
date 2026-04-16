package repository;

import model.BookItem;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private List<BookItem> bookItems;

    public BookRepository() {
        this.bookItems = new ArrayList<>();
    }

    public void addBookItem(BookItem item) {
        bookItems.add(item);
    }

    public List<BookItem> findAvailableByBookId(int bookId) {
        List<BookItem> result = new ArrayList<>();
        for (BookItem item : bookItems) {
            if (item.getBook().getBookId() == bookId && item.isAvailable()) {
                result.add(item);
            }
        }
        return result;
    }

    public BookItem findByBarcode(String barcode) {
        for (BookItem item : bookItems) {
            if (item.getBarcode().equals(barcode)) {
                return item;
            }
        }
        return null;
    }
}