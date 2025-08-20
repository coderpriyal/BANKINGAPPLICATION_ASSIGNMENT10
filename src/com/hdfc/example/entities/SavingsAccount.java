package com.hdfc.example.entities;
import com.hdfc.example.enums.AccountType;

import java.math.BigDecimal;

public class SavingsAccount extends Account{
    public static final BigDecimal interest_rate = new BigDecimal(6);
    public static final BigDecimal minimum_balance = new BigDecimal(1000);

    public SavingsAccount() {
        super();
        setType(AccountType.SAVINGS);

    }

    public SavingsAccount(String accountNo, String customerId,  BigDecimal balance) {
        super(accountNo, customerId, AccountType.SAVINGS, balance);
    }

    @Override
    public BigDecimal getInterestRate() {
        return null;
    }

    @Override
    public BigDecimal getMinimumBalance() {
        return null;
    }
    @Override
    public String toString() {
        return "Savings Account{" +
                "accountNo='" + getAccountNo() + '\'' +
                ", customerId='" + getCustomerId() + '\'' +
                ", type=" + getType() +
                ", balance=" + getBalance() +
                '}';
    }


}

