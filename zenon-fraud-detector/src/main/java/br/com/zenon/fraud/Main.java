package br.com.zenon.fraud;

import java.io.IOException;
import java.util.Optional;

public class Main {

    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";
        String invalidFile = "paysim_with_bad_data.csv";

        TransactionRepository transactionListTransactionRepository = new TransactionListTransactionRepository();
        TransactionRepository transactionMapTransactionRepository = new TransactionMapTransactionRepository();
        try {
            transactionListTransactionRepository.loadDataFromFile(basePath + validFile);
            transactionMapTransactionRepository.loadDataFromFile(basePath + validFile);
            String originName = "C707662966";
            print(transactionListTransactionRepository, originName);
            print(transactionMapTransactionRepository, originName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void print(TransactionRepository transactionRepository, String originName) {
        long init = System.nanoTime();
        Optional<Transaction> transaction = transactionRepository.findByTransactionName(originName);
        if (transaction.isPresent()) {
            System.out.println(transaction.get());
        } else {
            System.out.println(("Transacao nao encontrada para o cliente " + transaction));
        }
        System.out.println("Tempo de pesquisa usando: " +
                transactionRepository.getClass().getSimpleName()  + " tempo: " +
                (System.nanoTime() - init) + " ns");
    }

    /*
    * Transacao nao encontrada para o cliente C707662962
    * Tempo de pesquisa usando: TransactionListTransactionRepository tempo: 12262187 ns
    *
    * Transacao nao encontrada para o cliente C707662962
    * Tempo de pesquisa usando: TransactionMapTransactionRepository tempo: 194441 ns
    *
    * */
}
