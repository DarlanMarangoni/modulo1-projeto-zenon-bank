package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends TransactionParseOperation {

    Optional<Transaction> findByTransactionOriginName(String name);

    void save(Transaction transaction);

    void saveMany(List<Transaction> transactions);
}
