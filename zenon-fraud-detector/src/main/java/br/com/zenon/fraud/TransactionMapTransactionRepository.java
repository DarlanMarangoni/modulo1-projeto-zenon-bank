package br.com.zenon.fraud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TransactionMapTransactionRepository implements TransactionRepository {

    public static final int MAX_SIZE = 100_000;

    Map<String, Transaction> transactions = new HashMap<>(0);

    @Override
    public Optional<Transaction> findByTransactionOriginName(String name) {
        return Optional.ofNullable(transactions.get(name))
                .isPresent() ? Optional.of(transactions.get(name)) : Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {}

    @Override
    public void saveMany(List<Transaction> transactions) {

    }
}
