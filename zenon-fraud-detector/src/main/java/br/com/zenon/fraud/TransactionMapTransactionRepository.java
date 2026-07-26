package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TransactionMapTransactionRepository implements TransactionRepository {

    public static final int MAX_SIZE = 100_000;

    Map<String, Transaction> transactions = new HashMap<>(0);

    @Override
    public Optional<Transaction> findByTransactionOriginName(String name) {
        return Optional.ofNullable(transactions.get(name))
                .isPresent() ? Optional.of(transactions.get(name)) : Optional.empty();
    }

    @Override
    public Optional<List<Transaction>> getAllTransactions() {
        return Optional.of(transactions.values().stream().toList());
    }

    @Override
    public void loadDataFromFile(String fileName) throws IOException {
        if (!transactions.isEmpty()) {
            return;
        }
        try (var lines = Files.lines(Path.of(fileName))) {
            var content = lines/*.limit(MAX_SIZE)*/.toList();
            for (int i = 1; i < content.size(); i++) {
                var row = content.get(i);
                var cols = row.split(",");
                try {
                    isNotNull(cols);
                    String originName = parseName(cols[3]);
                    transactions.put(originName, new Transaction(
                            parseStep(cols[0]),
                            TransactionType.valueOf(cols[1]),
                            BigDecimal.valueOf(parseDouble(cols[2], "amount ")),
                            new TransactionCustomer(originName,
                                    BigDecimal.valueOf(parseDouble(cols[4], "oldBalance ")),
                                    BigDecimal.valueOf(parseDouble(cols[5], "newBalance "))),
                            new TransactionCustomer(parseName(cols[6]),
                                    BigDecimal.valueOf(parseDouble(cols[7], "oldBalance ")),
                                    BigDecimal.valueOf(parseDouble(cols[8], "newBalance "))),
                            cols[9].equals("1"),
                            cols[10].equals("1")
                    ));
                } catch (Exception e) {
                    System.err.println("Erro: " + row + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void save(Transaction transaction) {}
}
