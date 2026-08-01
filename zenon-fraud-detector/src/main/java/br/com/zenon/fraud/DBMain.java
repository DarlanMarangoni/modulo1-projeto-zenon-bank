package br.com.zenon.fraud;

public class DBMain {


    static void main() {
        String basePath = "/home/darlan/pos-graduacao/modulo1-projeto-zenon-bank/data/";
        String validFile = "PS_20174392719_1491204439457_log.csv";

        long init = System.nanoTime();
        EfficientTransactionIngestor ingestor = new EfficientTransactionIngestor();
        TransactionRepository transactionRepository = new TransactionSQLRepository();
        ingestor.readBacth(basePath + validFile, transactionRepository::saveMany);
        System.out.println("Tempo de execução: " + (System.nanoTime() - init) + " ns.");
    }
}

/*
* Tempo de execução: 485537504225 ns = 485s
* Tempo de execução: 60449468042 ns = 60s 10 Threads e 5_000 batch size
*
*
* */