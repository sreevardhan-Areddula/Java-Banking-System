package com.bank.dao;

import com.bank.model.Transaction;

import java.util.List;

public interface TransactionDAO {

    void logTransaction(Transaction txn);

    List<Transaction> getHistoryByAccount(int accNo);
}
