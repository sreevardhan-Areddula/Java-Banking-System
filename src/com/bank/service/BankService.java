package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.dao.AccountDAOImpl;
import com.bank.dao.TransactionDAO;
import com.bank.dao.TransactionDAOImpl;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.model.Transaction;

import java.sql.Timestamp;
import java.util.List;

public class BankService {

    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public BankService() {
        this.accountDAO = new AccountDAOImpl();
        this.transactionDAO = new TransactionDAOImpl();
    }

    public Account openAccount(String name,
                               String type,
                               double initialDeposit,
                               String pin)
            throws InvalidAmountException {

        if (initialDeposit < 0) {
            throw new InvalidAmountException(
                    "Initial deposit cannot be negative");
        }

        Account account = new Account();
        account.setAccountHolder(name);
        account.setAccountType(type);
        account.setBalance(initialDeposit);
        account.setPin(pin);

        return accountDAO.createAccount(account);
    }

    public void deposit(int accNo, double amount,String pin)
            throws AccountNotFoundException,
            InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero");
        }

        Account account =
                accountDAO.getAccountByNumber(accNo);
        if (!account.getPin().equals(pin)) {
            throw new RuntimeException("Invalid PIN");
        }
        double newBalance =
                account.getBalance() + amount;

        accountDAO.updateBalance(accNo, newBalance);

        Transaction txn = new Transaction();
        txn.setAccountNumber(accNo);
        txn.setType("DEPOSIT");
        txn.setAmount(amount);
        txn.setBalanceAfter(newBalance);
        txn.setTxnTime(
                new Timestamp(System.currentTimeMillis()));

        transactionDAO.logTransaction(txn);
    }

    public void withdraw(int accNo,
                         double amount,
                         String pin)
            throws AccountNotFoundException,
            InsufficientFundsException,
            InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero");
        }

        Account account =
                accountDAO.getAccountByNumber(accNo);

        if (!account.getPin().equals(pin)) {
            throw new InvalidAmountException("Invalid PIN");
        }

        if (account.getBalance() < amount) {
            throw new InsufficientFundsException(
                    "Insufficient balance");
        }

        double newBalance =
                account.getBalance() - amount;

        accountDAO.updateBalance(accNo, newBalance);

        Transaction txn = new Transaction();
        txn.setAccountNumber(accNo);
        txn.setType("WITHDRAW");
        txn.setAmount(amount);
        txn.setBalanceAfter(newBalance);
        txn.setTxnTime(
                new Timestamp(System.currentTimeMillis()));

        transactionDAO.logTransaction(txn);
    }

    public void transfer(int fromAcc,
                         int toAcc,
                         double amount,
                         String pin)
            throws AccountNotFoundException,
            InsufficientFundsException,
            InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Transfer amount must be greater than zero");
        }

        Account sender =
                accountDAO.getAccountByNumber(fromAcc);

        Account receiver =
                accountDAO.getAccountByNumber(toAcc);

        if (!sender.getPin().equals(pin)) {
            throw new InvalidAmountException("Invalid PIN");
        }

        if (sender.getBalance() < amount) {
            throw new InsufficientFundsException(
                    "Insufficient balance");
        }

        double senderBalance =
                sender.getBalance() - amount;

        double receiverBalance =
                receiver.getBalance() + amount;

        accountDAO.updateBalance(
                fromAcc,
                senderBalance);

        accountDAO.updateBalance(
                toAcc,
                receiverBalance);

        Transaction debitTxn = new Transaction();
        debitTxn.setAccountNumber(fromAcc);
        debitTxn.setType("TRANSFER_OUT");
        debitTxn.setAmount(amount);
        debitTxn.setBalanceAfter(senderBalance);
        debitTxn.setTxnTime(
                new Timestamp(System.currentTimeMillis()));

        transactionDAO.logTransaction(debitTxn);

        Transaction creditTxn = new Transaction();
        creditTxn.setAccountNumber(toAcc);
        creditTxn.setType("TRANSFER_IN");
        creditTxn.setAmount(amount);
        creditTxn.setBalanceAfter(receiverBalance);
        creditTxn.setTxnTime(
                new Timestamp(System.currentTimeMillis()));

        transactionDAO.logTransaction(creditTxn);
    }

    public double checkBalance(int accNo, String pin)
            throws AccountNotFoundException {

        Account account =
                accountDAO.getAccountByNumber(accNo);

        if (!account.getPin().equals(pin)) {
            throw new RuntimeException("Invalid PIN");
        }

        return account.getBalance();
    }

    public List<Transaction> viewStatement(int accNo) {
        return transactionDAO.getHistoryByAccount(accNo);
    }

    public void closeAccount(int accNo,
                             String pin)
            throws AccountNotFoundException {

        Account account =
                accountDAO.getAccountByNumber(accNo);

        if (!account.getPin().equals(pin)) {
            throw new RuntimeException("Invalid PIN");
        }

        accountDAO.deleteAccount(accNo);
    }

    public boolean validatePin(int accNo,
                               String pin) {

        try {
            Account account =
                    accountDAO.getAccountByNumber(accNo);

            return account.getPin().equals(pin);

        } catch (AccountNotFoundException e) {
            return false;
        }
    }
}