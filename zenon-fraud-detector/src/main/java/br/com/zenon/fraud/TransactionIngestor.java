package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> readTransactions(String fileName) throws IOException {
        var transactions = new ArrayList<Transaction>(0);
        var lines = Files.readAllLines(Path.of(fileName));
        for (int i = 1; i < 1001; i++) {
            var row = lines.get(i);
            var col = row.split(",");
            transactions.add(new Transaction(
                    Integer.parseInt(col[0]),
                    TransactionType.valueOf(col[1]),
                    BigDecimal.valueOf(Double.parseDouble(col[2])),
                    new TransactionCustomer(col[3],
                    BigDecimal.valueOf(Double.parseDouble(col[4])),
                    BigDecimal.valueOf(Double.parseDouble(col[5]))),
                    new TransactionCustomer(col[6],
                    BigDecimal.valueOf(Double.parseDouble(col[7])),
                    BigDecimal.valueOf(Double.parseDouble(col[8]))),
                    Boolean.parseBoolean(col[9]),
                    Boolean.parseBoolean(col[10])
            ));
        }
        return transactions;
    }
}
