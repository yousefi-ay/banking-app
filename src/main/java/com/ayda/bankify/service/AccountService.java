package com.ayda.bankify.service;


import com.ayda.bankify.entity.Account;
import java.math.BigDecimal;
import java.util.List;

public interface AccountService {

    Account createAccount (Long customerId, String accountNumber, BigDecimal initialBalance);
    Account getAccountByNumber (String accountNumber);
    void deposit(String accountNumber , BigDecimal amount);
    void withdraw(String accountNumber, BigDecimal amount);
    List<Account> getAllAccounts();


}
