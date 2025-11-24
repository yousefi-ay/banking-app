package com.ayda.bankify.service.report;


import com.ayda.bankify.entity.Transaction;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TransactionReportBuilder {

    private Transaction transaction;

    public TransactionReportBuilder() {
        System.out.println("TransactionReportBuilder created");
    }

    // init برای lifecycle
    public void init() {
        System.out.println("TransactionReportBuilder initialized");
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    public String buildReport() {
        if (transaction == null) return "No transaction set";

        String report = String.format(
                "Transaction Report: ID=%d, Type=%s, Amount=%s, Account=%d",
                transaction.getId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getAccount().getId()
        );

        log.info("Report built: {}", report);
        return report;
    }
}
