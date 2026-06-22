package com.bank.dao;

import com.bank.model.Transaction;
import com.bank.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    @Override
    public void logTransaction(Transaction txn) {

        String sql = """
                INSERT INTO transactions
                (account_number, type, amount, balance_after, txn_time)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, txn.getAccountNumber());
            ps.setString(2, txn.getType());
            ps.setDouble(3, txn.getAmount());
            ps.setDouble(4, txn.getBalanceAfter());
            ps.setTimestamp(5, txn.getTxnTime());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Transaction> getHistoryByAccount(int accNo) {

        List<Transaction> transactions = new ArrayList<>();

        String sql = """
                SELECT *
                FROM transactions
                WHERE account_number = ?
                ORDER BY txn_time DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accNo);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Transaction txn = new Transaction();

                txn.setTransactionId(
                        rs.getInt("transaction_id"));

                txn.setAccountNumber(
                        rs.getInt("account_number"));

                txn.setType(
                        rs.getString("type"));

                txn.setAmount(
                        rs.getDouble("amount"));

                txn.setBalanceAfter(
                        rs.getDouble("balance_after"));

                txn.setTxnTime(
                        rs.getTimestamp("txn_time"));

                transactions.add(txn);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return transactions;
    }
}