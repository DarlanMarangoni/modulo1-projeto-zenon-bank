package br.com.zenon.fraud;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class DBMain {


    static void main() throws IOException {

        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        TransactionIngestor ingestor = new TransactionIngestor();

        List<Transaction> transactions = ingestor.read(basePath + validFile);

        TransactionRepository transactionRepository = new TransactionSQLRepository();

        long init = System.nanoTime();
        transactionRepository.saveMany(transactions);

        Optional<Transaction> transactionOptional = transactionRepository.findByTransactionOriginName("C1231006815");
        transactionOptional.ifPresent(System.out::println);
        System.out.println("Tempo de execução: " + (System.nanoTime() - init) + " ns.");
    }
}
