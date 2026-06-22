package com.bank.dao;
import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;
import com.bank.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    @Override
    public Account createAccount(Account acc) {

        String sql = """
                INSERT INTO accounts
                (account_holder, account_type, balance, pin)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, acc.getAccountHolder());
            ps.setString(2, acc.getAccountType());
            ps.setDouble(3, acc.getBalance());
            ps.setString(4, acc.getPin());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                acc.setAccountNumber(rs.getInt(1));
            }

            return acc;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Account getAccountByNumber(int accNo)
            throws AccountNotFoundException {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Account acc = new Account();

                acc.setAccountNumber(rs.getInt("account_number"));
                acc.setAccountHolder(rs.getString("account_holder"));
                acc.setAccountType(rs.getString("account_type"));
                acc.setBalance(rs.getDouble("balance"));
                acc.setPin(rs.getString("pin"));
                acc.setCreatedAt(rs.getTimestamp("created_at"));

                return acc;
            }

            throw new AccountNotFoundException(
                    "Account not found with number: " + accNo);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateBalance(int accNo, double newBalance) {

        String sql =
                "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newBalance);
            ps.setInt(2, accNo);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteAccount(int accNo) {

        String sql =
                "DELETE FROM accounts WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accNo);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Account> getAllAccounts() {

        List<Account> accounts = new ArrayList<>();

        String sql = "SELECT * FROM accounts";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Account acc = new Account();

                acc.setAccountNumber(
                        rs.getInt("account_number"));
                acc.setAccountHolder(
                        rs.getString("account_holder"));
                acc.setAccountType(
                        rs.getString("account_type"));
                acc.setBalance(
                        rs.getDouble("balance"));
                acc.setPin(
                        rs.getString("pin"));
                acc.setCreatedAt(
                        rs.getTimestamp("created_at"));

                accounts.add(acc);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return accounts;
    }
}