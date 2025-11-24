package com.ayda.bankify.service;

import com.ayda.bankify.entity.Account;
import com.ayda.bankify.entity.Transaction;
import com.ayda.bankify.repository.AccountRepository;
import com.ayda.bankify.service.report.ReportService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class AccountServiceImplTest {

    @Mock
    AccountRepository accountRepository;
    @Mock
    EntityManager entityManager;
    @Mock
    FraudDetectionServiceImpl fraudDetectionService;

    @Mock
    ReportService reportService;

    @InjectMocks
    AccountServiceImpl accountService;


    @Test
    void deposit_shouldIncreaseBalance() {
        // given
        String accountNumber = "AD20";
        BigDecimal oldBalance = BigDecimal.valueOf(100);
        BigDecimal depositAmount = BigDecimal.valueOf(50);

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(oldBalance);


        // mock repository behavior
        when(accountRepository.findAccountByAccountNumber(accountNumber))
                .thenReturn(Optional.of(account));

        // when
        accountService.deposit(accountNumber, depositAmount);


        // then
        assertEquals(BigDecimal.valueOf(150), account.getBalance());
        Mockito.verify(entityManager).merge(account);


    }
}
