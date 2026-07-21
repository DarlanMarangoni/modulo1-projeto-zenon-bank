package br.com.zenon.fraud;

import java.io.IOException;

public class Main {

    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";
        String invalidFile = "paysim_with_bad_data.csv";

        var transactionIngestor = new TransactionIngestor();
        try {
            var transactions = transactionIngestor.readTransactions(basePath + invalidFile);
            transactions.ifPresent(transactionArrayList -> transactionArrayList.forEach(System.out::println));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
