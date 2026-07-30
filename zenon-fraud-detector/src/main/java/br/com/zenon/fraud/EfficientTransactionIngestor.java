package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class EfficientTransactionIngestor implements TransactionParseOperation {

    public Stream<Transaction> readStream(String fileName) {
        try {
            var lines = Files.lines(Path.of(fileName));
            return lines
                    .skip(1)
                    .limit(10_000)
                    .map(line -> {
                String[] cols = line.split(",");
                isNotNull(cols);
                return new Transaction(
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
                );
            });
        } catch (Exception e) {
            System.err.println("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
            throw new RuntimeException("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
