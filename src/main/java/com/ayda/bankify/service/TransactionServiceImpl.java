package com.ayda.bankify.service;


import com.ayda.bankify.entity.Transaction;
import com.ayda.bankify.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{

    TransactionRepository transactionRepository;

    @Autowired
    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }


    @Override
    @Transactional(readOnly = true)
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    // Todo
    @Transactional(readOnly = true)
    public List<Transaction> getTransactionsForAccount(Long accountId) {
        // اگر query خاص لازم باشه اینجا از repository سفارشی استفاده کن
        return transactionRepository.findAll().stream()
                .filter(t -> t.getAccount() != null && t.getAccount().getId().equals(accountId))
                .toList();
    }

}
