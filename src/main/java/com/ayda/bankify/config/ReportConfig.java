package com.ayda.bankify.config;


import com.ayda.bankify.service.report.TransactionReportBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ReportConfig {


    @Bean
    @Scope("prototype")
    public TransactionReportBuilder reportBuilder ()
    {
        TransactionReportBuilder builder = new TransactionReportBuilder();
        builder.init();
        return builder;
    }
}
