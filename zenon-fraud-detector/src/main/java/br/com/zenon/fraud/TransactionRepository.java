package br.com.zenon.fraud;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends TransactionParseOperation {

    Optional<Transaction> findByTransactionName(String name);

    Optional<List<Transaction>> getAllTransactions();

    void loadDataFromFile(String fileName) throws IOException;

}
