package com.bank.dao;

import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;

import java.util.List;

public interface AccountDAO {

    Account createAccount(Account acc);

    Account getAccountByNumber(int accNo)
            throws AccountNotFoundException;

    void updateBalance(int accNo, double newBalance);

    void deleteAccount(int accNo);

    List<Account> getAllAccounts();
}
