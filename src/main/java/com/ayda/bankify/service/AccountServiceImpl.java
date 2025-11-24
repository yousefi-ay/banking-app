package com.ayda.bankify.service;

import com.ayda.bankify.entity.Account;
import com.ayda.bankify.entity.Customer;
import com.ayda.bankify.entity.Transaction;
import com.ayda.bankify.entity.TransactionType;
import com.ayda.bankify.repository.AccountRepository;
import com.ayda.bankify.repository.CustomerRepository;
import com.ayda.bankify.service.report.ReportService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;


@Slf4j
@Service
public class AccountServiceImpl implements AccountService{

    AccountRepository accountRepository;
    CustomerRepository customerRepository;
    FraudDetectionService fraudDetectionService;
    ReportService reportService;


    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository, FraudDetectionService fraudDetectionService, ReportService reportService, EntityManager entityManager) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.fraudDetectionService = fraudDetectionService;
        this.reportService = reportService;
        this.entityManager = entityManager;
    }

    @PersistenceContext
    EntityManager entityManager;

    @Override
    @Transactional
    public Account createAccount(Long customerId, String accountNumber, BigDecimal initialBalance) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->new RuntimeException("customer Not Found"));

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setCustomer(customer);
        account.setBalance(initialBalance);

        entityManager.persist(account);
        return account;
    }

    @Override
    public Account getAccountByNumber(String accountNumber) {
       Account account =accountRepository.findAccountByAccountNumber(accountNumber)
               .orElseThrow(()->new RuntimeException(" account not found"));
       return account;
    }

    @Transactional(isolation = Isolation.REPEATABLE_READ)
    @Override
    public void deposit(String accountNumber, BigDecimal amount) {

        Account account = getAccountByNumber(accountNumber);


        Transaction t = Transaction.builder()
                .account(account)
                .amount(amount)
                .transactionType(TransactionType.DEPOSIT)
                .build();

        if (fraudDetectionService.isFraudulent(account,t))
        {
            throw new RuntimeException("Transaction flagged as potential fraud");
        }

        account.setBalance(account.getBalance().add(amount));
        entityManager.merge(account);
        entityManager.persist(t);

        String report = reportService.generateReport(t);
        log.info(" report is : {}",report);
    }

    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void withdraw(String accountNumber, BigDecimal amount) {
        Account account = getAccountByNumber(accountNumber);

        Transaction t = Transaction.builder()
                .account(account)
                .amount(amount)
                .transactionType(TransactionType.WITHDRAW)
                .build();

        if (fraudDetectionService.isFraudulent(account,t))
        {
            throw new RuntimeException("Transaction flagged as potential fraud");
        }

        if (account.getBalance().compareTo(amount) < 0)
        {
            throw new RuntimeException("Insufficient balance!");
        }

        account.setBalance(account.getBalance().subtract(amount));
        entityManager.merge(account);
        entityManager.persist(t);



    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}
