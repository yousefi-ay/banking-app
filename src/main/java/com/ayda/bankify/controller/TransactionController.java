package com.ayda.bankify.controller;


import com.ayda.bankify.entity.Transaction;
import com.ayda.bankify.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById (@PathVariable Long id)
    {
        Transaction transactionById = transactionService.getTransactionById(id);
       return ResponseEntity.status(HttpStatus.FOUND).body(transactionById);

    }

    @GetMapping("/allTransactions")
    public ResponseEntity<List<Transaction>> getAllTransactions ()
    {

        List<Transaction> allTransactions = transactionService.getAllTransactions();
        return ResponseEntity.status(HttpStatus.FOUND).body(allTransactions);

    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactionsForAccount (@PathVariable Long accountId)
    {
        List<Transaction> transactionsForAccount = transactionService.getTransactionsForAccount(accountId);
        return ResponseEntity.status(HttpStatus.FOUND).body(transactionsForAccount);

    }


}
