package br.com.zenon.fraud;

import java.io.IOException;

public class Main {

    static void main() {

        var transactionIngestor = new TransactionIngestor();
        try {
            var transactions = transactionIngestor.readTransactions("/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/PS_20174392719_1491204439457_log.csv");
            for (int i = 0; i < 10; i++) {
                System.out.println(transactions.get(i));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
