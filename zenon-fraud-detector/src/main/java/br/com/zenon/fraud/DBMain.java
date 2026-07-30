package br.com.zenon.fraud;

import java.util.Optional;
import java.util.stream.Stream;

public class DBMain {


    static void main() {

        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        EfficientTransactionIngestor ingestor = new EfficientTransactionIngestor();

        Stream<Transaction> transactions = ingestor.readStream(basePath + validFile);

        TransactionRepository transactionRepository = new TransactionSQLRepository();

        long init = System.nanoTime();
        transactions.forEach(transactionRepository::save);

        Optional<Transaction> transactionOptional = transactionRepository.findByTransactionOriginName("C1231006815");
        transactionOptional.ifPresent(System.out::println);
        System.out.println("Tempo de execução: " + (System.nanoTime() - init) + " ns.");
    }
}
