package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class EfficientTransactionIngestor implements TransactionParseOperation {

    public static final int FRAUD_LIMIT = 3000;

    public void readBacth(String fileName, Consumer<List<Transaction>> batchConsumer) {
        try (var lines = Files.lines(Path.of(fileName)).skip(1);
             var executorService = Executors.newFixedThreadPool(10)) {

            var iterator = lines.iterator();

            List<String> lineBatch = new ArrayList<>(FRAUD_LIMIT);
            while (iterator.hasNext()) {
                var line = iterator.next();
                lineBatch.add(line);

                if (lineBatch.size() >= FRAUD_LIMIT) {
                    List<String> copy = List.copyOf(lineBatch);
                    executorService.submit(() -> executeBatch(copy, batchConsumer));
                    lineBatch.clear();
                }

            }
            if (!lineBatch.isEmpty()) {
                executorService.submit(() -> executeBatch(lineBatch, batchConsumer));
            }

        } catch (Exception e) {
            System.err.println("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
            throw new RuntimeException("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private void executeBatch(List<String> lineBatch, Consumer<List<Transaction>> batchConsumer) {
        var transactionBatch = lineBatch.stream()
                .map(this::parseTransaction)
                .toList();
        batchConsumer.accept(transactionBatch);
    }


    public Stream<Transaction> readStream(String fileName) {
        try {
            return Files.lines(Path.of(fileName))
                    .skip(1)
                    .limit(FRAUD_LIMIT)
                    .map(this::parseTransaction);
        } catch (Exception e) {
            System.err.println("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
            throw new RuntimeException("Erro: " + fileName + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private Transaction parseTransaction(String line) {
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
    }
}
