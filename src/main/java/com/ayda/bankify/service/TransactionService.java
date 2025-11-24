package com.ayda.bankify.service;

import com.ayda.bankify.entity.Transaction;
import com.ayda.bankify.entity.TransactionType;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {

    Transaction getTransactionById(Long id);
    List<Transaction> getAllTransactions();
    List<Transaction> getTransactionsForAccount(Long accountId);
}
