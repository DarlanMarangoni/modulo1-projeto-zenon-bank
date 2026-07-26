package br.com.zenon.fraud;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionListTransactionRepository implements TransactionRepository {

    public static final int MAX_SIZE = 100_000;

    List<Transaction> transactions = new ArrayList<>(0);

    @Override
    public Optional<Transaction> findByTransactionOriginName(String name) {
        return transactions.stream()
                .filter(transaction -> transaction.origin().name().equals(name))
                .findFirst();
    }

    @Override
    public void save(Transaction transaction) {}

    @Override
    public void saveMany(List<Transaction> transactions) {

    }


}
