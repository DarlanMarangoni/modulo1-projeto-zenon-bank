package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Main {

    private static DecimalFormat df = new DecimalFormat("###0.00");

    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        printReport(basePath, validFile);
    }

    private static void printReport(String basePath, String validFile) {
        TransactionReport transactionMapTransactionRepository = new TransactionReport();

        var size = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .count();

        System.out.println("Total de linhas: " + size);

        var count = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .filter(Transaction::isFraud)
                .count();
        System.out.println("Total de Fraudes: " + count);

        var totalTransacionado = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .map(Transaction::amount)
                .reduce(BigDecimal::add);
        totalTransacionado.ifPresent(value -> System.out.println("Total transacionado: " + df.format(value)));
    }
}
