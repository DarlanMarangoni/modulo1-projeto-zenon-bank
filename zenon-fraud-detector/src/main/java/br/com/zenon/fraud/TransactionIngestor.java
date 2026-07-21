package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Optional;

public class TransactionIngestor {

    public Optional<ArrayList<Transaction>> readTransactions(String fileName) throws IOException {
        var transactions = new ArrayList<Transaction>(0);
        var lines = Files.readAllLines(Path.of(fileName));
        for (int i = 1; i < lines.size(); i++) {
            var row = lines.get(i);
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
                        Boolean.parseBoolean(cols[9]),
                        Boolean.parseBoolean(cols[10])
                ));
            } catch (Exception e) {
                System.err.println("Erro: " + row + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
        return Optional.of(transactions);
    }

    private static String parseName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("name should not be empty");
        }
        return name;
    }

    private static double parseDouble(String col, String field) {
        double value = Double.parseDouble(col);
        if (value < 0.0) {
            throw new IllegalArgumentException(field + " should be positive: " + col);
        }
        return value;
    }

    private static Integer parseStep(String col) {
        int value = Integer.parseInt(col);
        if (value < 1) {
            throw new IllegalArgumentException(String.format("step should be positive: " + col));
        }
        return value;
    }

    private static void isNotNull(String[] col) {
        for (int i = 0; i < col.length; i++) {
            if (col[i] == null) {
                throw new IllegalArgumentException("Column " + i + " is null");
            }
        }
    }
}
