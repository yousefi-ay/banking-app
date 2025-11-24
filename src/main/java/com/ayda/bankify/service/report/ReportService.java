package com.ayda.bankify.service.report;


import com.ayda.bankify.entity.Transaction;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    ObjectProvider<TransactionReportBuilder> reportBuilderProvider ;

@Autowired
    public ReportService(ObjectProvider<TransactionReportBuilder> reportBuilderProvider) {
        this.reportBuilderProvider = reportBuilderProvider;
    }

    public String generateReport(Transaction transaction) {
        TransactionReportBuilder builder = reportBuilderProvider.getObject(); // هر بار new
        builder.setTransaction(transaction);
        return builder.buildReport();
    }
}
