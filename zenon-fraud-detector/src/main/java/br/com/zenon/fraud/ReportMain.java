package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {

    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        printReport(basePath, validFile);
    }

    private static void printReport(String basePath, String validFile) {
//        Locale locale = Locale.of("en", "US");
        Locale locale = Locale.of("pt", "BR");
        ResourceBundle reportBundle = ResourceBundle.getBundle("report", locale);
        NumberFormat currencyInstance = DecimalFormat.getCurrencyInstance(locale);
        NumberFormat instance = DecimalFormat.getInstance(locale);

        TransactionReport transactionMapTransactionRepository = new TransactionReport();

        var size = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .count();

        System.out.println(reportBundle.getString("report.total.lines") + instance.format(size));

        var count = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .filter(Transaction::isFraud)
                .count();
        System.out.println(reportBundle.getString("report.total.fraud")  + instance.format(count));

        var totalTransacionado = transactionMapTransactionRepository.getTransactionStream(basePath + validFile)
                .map(Transaction::amount)
                .reduce(BigDecimal::add);
        totalTransacionado.ifPresent(value -> System.out.println(reportBundle.getString("report.total.transaction")  + currencyInstance.format(value)));
    }
}
