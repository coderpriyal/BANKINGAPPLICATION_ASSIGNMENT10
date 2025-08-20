package com.hdfc.example.exceptions;

public class InvalidDepositValue extends RuntimeException {
    public InvalidDepositValue(String message) {

        super(message);
    }
}
