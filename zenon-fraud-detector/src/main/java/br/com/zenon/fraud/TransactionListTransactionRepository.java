package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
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
    public Optional<List<Transaction>> getAllTransactions() {
        return Optional.of(transactions);
    }

    @Override
    public void loadDataFromFile(String fileName) throws IOException {
        if (!transactions.isEmpty()) {
            return;
        }
        try (var lines = Files.lines(Path.of(fileName))) {
            var content = lines.limit(MAX_SIZE).toList();
            for (int i = 1; i < content.size(); i++) {
                var row = content.get(i);
                var cols = row.split(",");
                try {
                    isNotNull(cols);
                    transactions.add(new Transaction(
                            parseStep(cols[0]),
                            TransactionType.valueOf(cols[1]),
                            BigDecimal.valueOf(parseDouble(cols[2], "amount ")),
                            new TransactionCustomer(parseName(cols[3]),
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
