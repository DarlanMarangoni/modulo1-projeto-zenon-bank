package br.com.zenon.fraud;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Optional;

public class Main {

    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        DecimalFormat decimalFormat = new DecimalFormat("###0.00");

        TransactionRepository transactionMapTransactionRepository = new TransactionMapTransactionRepository();
        try {
            transactionMapTransactionRepository.loadDataFromFile(basePath + validFile);

            Optional<List<Transaction>> allTransactions = transactionMapTransactionRepository.getAllTransactions();

            allTransactions.ifPresent(value -> {
                var fraudeAnalyzer = new FraudeAnalyzer();
                fraudeAnalyzer.printSize(value);
                fraudeAnalyzer.printFraudAmount(value);
                fraudeAnalyzer.printTransactionsSum(value);
            });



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
}
