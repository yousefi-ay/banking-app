package com.ayda.bankify.service;

import com.ayda.bankify.entity.Account;
import com.ayda.bankify.entity.Transaction;

public interface FraudDetectionService {
    public boolean isFraudulent(Account account, Transaction tx);
}
