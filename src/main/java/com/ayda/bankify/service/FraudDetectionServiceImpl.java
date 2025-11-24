package com.ayda.bankify.service;


import com.ayda.bankify.entity.Account;
import com.ayda.bankify.entity.Transaction;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FraudDetectionServiceImpl implements FraudDetectionService{

    // این map تنها دلیل singleton بودن کلاس است
    // چون state در خودش نگه می‌دارد
    private final Map<Long, Integer> transactionCount = new ConcurrentHashMap<>();
    private static final int MAX_ALLOWED = 3;


    @Override
    public boolean isFraudulent(Account account, Transaction tx) {

        if (account== null || tx ==null)
          return false;

        Long id = account.getId();

        transactionCount.putIfAbsent(id,0);

        int newCount=transactionCount.get(id) + 1;
        transactionCount.put(id,newCount);

        if (newCount > MAX_ALLOWED)
        {
            System.out.println("***********" +
                    "" +
                    "true");
            return true;
        }
        System.out.println("*********false");
        return false;
    }
}
