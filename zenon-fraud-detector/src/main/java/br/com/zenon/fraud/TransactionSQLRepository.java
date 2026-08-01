package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.*;
import java.util.List;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository {

    private static final String URL = "jdbc:mysql://localhost:3306/unipds-modulo-1?rewriteBatchedStatements=true";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";
    public static final int JDBC_BATCH_SIZE = 10_000;

    private Connection connection;

    public TransactionSQLRepository() {
        createConnection();
    }

    @Override
    public Optional<Transaction> findByTransactionOriginName(String name) {
        String query = """
                SELECT step
                     , type
                     , amount
                     , fraud
                     , flagged_fraud
                     , origin_name           as originName
                     , origin_new_balance    as originNewBalance
                     , origin_old_balance    as originOldBalance
                     , recipient_name        as recipientName
                     , recipient_old_balance as recipientNewBalance
                     , recipient_old_balance as recipientOldBalance
                FROM tb_transaction
                where origin_name = ?;
                """;
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            Transaction transaction = null;

            while (resultSet.next()) {
                int step = resultSet.getInt("step");
                String type = resultSet.getString("type");
                BigDecimal amount = resultSet.getBigDecimal("amount");
                boolean isFraud = resultSet.getBoolean("fraud");
                boolean isFlaggedFraud = resultSet.getBoolean("flagged_fraud");
                String originName = resultSet.getString("originName");
                BigDecimal originNewBalance = resultSet.getBigDecimal("originNewBalance");
                BigDecimal originOldBalance = resultSet.getBigDecimal("originOldBalance");
                String recipientName = resultSet.getString("recipientName");
                BigDecimal recipientNewBalance = resultSet.getBigDecimal("recipientNewBalance");
                BigDecimal recipientOldBalance = resultSet.getBigDecimal("recipientOldBalance");
                transaction = new Transaction(step,
                        TransactionType.valueOf(type),
                        amount,
                        new TransactionCustomer(originName, originNewBalance, originOldBalance),
                        new TransactionCustomer(recipientName, recipientNewBalance, recipientOldBalance),
                        isFraud,
                        isFlaggedFraud);
            }
            return Optional.of(transaction);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(Transaction transaction) {
        String sql = """
                insert into tb_transaction(step, type, amount, origin_name, origin_old_balance, origin_new_balance, recipient_name,
                                           recipient_old_balance, recipient_new_balance, fraud, flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                """;
        PreparedStatement preparedStatement = null;
        try {
            PreparedStatement prepareStatement = connection.prepareStatement(sql);
            prepareStatement.setInt(1, transaction.step());
            prepareStatement.setString(2, transaction.type().name());
            prepareStatement.setBigDecimal(3, transaction.amount());
            prepareStatement.setString(4, transaction.origin().name());
            prepareStatement.setBigDecimal(5, transaction.origin().newBalance());
            prepareStatement.setBigDecimal(6, transaction.origin().oldBalance());
            prepareStatement.setString(7, transaction.recipient().name());
            prepareStatement.setBigDecimal(8, transaction.recipient().newBalance());
            prepareStatement.setBigDecimal(9, transaction.recipient().oldBalance());
            prepareStatement.setBoolean(10, transaction.isFraud());
            prepareStatement.setBoolean(11, transaction.isFlaggedFraud());
            int linhasAfetadas = prepareStatement.executeUpdate();
            System.out.println(linhasAfetadas + " linha(s) inserida(s)");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveMany(List<Transaction> transactions) {
        String sql = """
                insert into tb_transaction(step, type, amount, origin_name, origin_old_balance, origin_new_balance, recipient_name,
                                           recipient_old_balance, recipient_new_balance, fraud, flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                """;
        PreparedStatement prepareStatement = null;
        try {
            prepareStatement = connection.prepareStatement(sql);
            connection.setAutoCommit(false);
            for (Transaction transaction : transactions) {
                prepareStatement.setInt(1, transaction.step());
                prepareStatement.setString(2, transaction.type().name());
                prepareStatement.setBigDecimal(3, transaction.amount());
                prepareStatement.setString(4, transaction.origin().name());
                prepareStatement.setBigDecimal(5, transaction.origin().newBalance());
                prepareStatement.setBigDecimal(6, transaction.origin().oldBalance());
                prepareStatement.setString(7, transaction.recipient().name());
                prepareStatement.setBigDecimal(8, transaction.recipient().newBalance());
                prepareStatement.setBigDecimal(9, transaction.recipient().oldBalance());
                prepareStatement.setBoolean(10, transaction.isFraud());
                prepareStatement.setBoolean(11, transaction.isFlaggedFraud());
                prepareStatement.addBatch();
            }
            IO.println("Executando batches...");
            prepareStatement.executeBatch();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                System.err.println();
            }
            e.printStackTrace();
        }
    }

    private void createConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection successful!");
        } catch (SQLException e) {
            throw new RuntimeException("Error on create database connection", e);
        }
    }
}