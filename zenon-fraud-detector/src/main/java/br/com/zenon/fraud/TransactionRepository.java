package br.com.zenon.fraud;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {

    Optional<Transaction> findByTransactionName(String name);

    Optional<List<Transaction>> getAllTransactions();

    void loadDataFromFile(String fileName) throws IOException;

    default String parseName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("name should not be empty");
        }
        return name;
    }

    default double parseDouble(String col, String field) {
        double value = Double.parseDouble(col);
        if (value < 0.0) {
            throw new IllegalArgumentException(field + " should be positive: " + col);
        }
        return value;
    }

    default Integer parseStep(String col) {
        int value = Integer.parseInt(col);
        if (value < 1) {
            throw new IllegalArgumentException(String.format("step should be positive: " + col));
        }
        return value;
    }

    default void isNotNull(String[] col) {
        for (int i = 0; i < col.length; i++) {
            if (col[i] == null) {
                throw new IllegalArgumentException("Column " + i + " is null");
            }
        }
    }

}
