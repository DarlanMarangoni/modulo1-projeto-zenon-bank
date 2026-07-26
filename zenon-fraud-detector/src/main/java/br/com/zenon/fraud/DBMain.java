package br.com.zenon.fraud;

import java.io.IOException;
import java.util.Optional;

public class DBMain {


    static void main() throws IOException {

        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        TransactionRepository transactionRepository = new TransactionSQLRepository();

        transactionRepository.loadDataFromFile(basePath + validFile);

        long init = System.nanoTime();
        transactionRepository.getAllTransactions().ifPresent(transactions -> {
            for (Transaction transaction : transactions) {
                transactionRepository.save(transaction);
            }
        });

        Optional<Transaction> transactionOptional = transactionRepository.findByTransactionOriginName("C1231006815");
        transactionOptional.ifPresent(System.out::println);
        System.out.println("Tempo de execução: " + (System.nanoTime() - init) + " ns.");
    }
}
