package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

public class FraudeAnalyzer {

    private DecimalFormat df = new DecimalFormat("###0.00");;

    void printFraudAmount(List<Transaction> transactions) {
        long amount = transactions.stream()
                .filter(Transaction::isFraud)
                .count();
        System.out.println("1. Total de Fraudes: " + amount);
    }

    void printMaxFraud(List<Transaction> transactions, int amount) {
        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .sorted(Comparator.reverseOrder())
                .limit(amount)
                .forEach(value -> System.out.println(df.format(value)));
    }

    void printSuspect(List<Transaction> transactions) {
        System.out.println("3. Clientes Suspeitos:");
        transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(5)
                .map(transaction -> transaction.origin().name())
                .collect(Collectors.toCollection(LinkedHashSet::new))
                .forEach(System.out::println);
    }

    void printLoss(List<Transaction> transactions) {
        System.out.println("3. Clientes Suspeitos:");
        BigDecimal totalLoss = transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("4. Prejuízo Total:" + totalLoss);
    }

    void printFraudsByType(List<Transaction> transactions) {
        System.out.println("5. Fraudes por Tipo:");
        transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::type)
                .collect(Collectors.groupingBy(Enum::name, TreeMap::new, Collectors.counting()))
                .forEach((key, value) -> System.out.println(" - " + key + ": " + value));
    }

    void printSize(List<Transaction> transactions) {
        System.out.println("6. Total de linhas: " + transactions.size());
    }

    void printTransactionsSum(List<Transaction> transactions) {
        Optional<BigDecimal> totalTransacionado = transactions.stream().map(Transaction::amount)
                .reduce(BigDecimal::add);
        totalTransacionado.ifPresent(value -> System.out.println("7. Total transacionado: " + df.format(value)));
    }
}
