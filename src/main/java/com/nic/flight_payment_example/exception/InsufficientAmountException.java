package com.nic.flight_payment_example.exception;

public class InsufficientAmountException  extends RuntimeException{

    public  InsufficientAmountException(String message){
        super(message);
    }
}
