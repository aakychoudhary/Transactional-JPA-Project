package com.nic.flight_payment_example.utils;

import com.nic.flight_payment_example.exception.InsufficientAmountException;

import java.util.HashMap;
import java.util.Map;

public class PayementUtils {

    private  static Map<String,Double> paymentMap=new HashMap<>();
    static {
        paymentMap.put("account1",12000.00);
        paymentMap.put("account2",10000.00);
        paymentMap.put("account3",5000.00);
        paymentMap.put("account4",12000.00);
        paymentMap.put("account5",2000.00);

    }

    public static void validateCreditLimit(String accNo, double paidAmount) {
        Double limit = paymentMap.get(accNo);

        if (limit == null) {
            throw new IllegalArgumentException("Account not found  " + "account name is "+accNo);
        }

        if (paidAmount > limit) {
            throw new RuntimeException("Insufficient account balance");
        }
    }
}
