package repository;

import model.Transaction;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    private List<Transaction> transactions;

    public TransactionRepository() {
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findActiveByMemberId(int memberId) {
        List<Transaction> result = new ArrayList<>();

        for (Transaction t : transactions) {
            if (t.getMember().getMemberId() == memberId && t.isActive()) {
                result.add(t);
            }
        }
        return result;
    }

    public Transaction findActiveByBarcode(String barcode) {
        for (Transaction t : transactions) {
            if (t.getBookItem().getBarcode().equals(barcode) && t.isActive()) {
                return t;
            }
        }
        return null;
    }
}