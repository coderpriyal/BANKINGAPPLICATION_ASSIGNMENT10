package com.hdfc.example.entities;
import com.hdfc.example.enums.AccountType;

import java.math.BigDecimal;

public class CurrentAccount extends Account{

    public static final BigDecimal interest_rate = new BigDecimal(4);
    public static final BigDecimal minimum_balance = new BigDecimal(0);

    public CurrentAccount() {
        super();
        setType(AccountType.CURRENT);

    }

    public CurrentAccount(String accountNo, String customerId,  BigDecimal balance) {
        super(accountNo, customerId, AccountType.CURRENT, balance);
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
        return "Current Account{" +
                "accountNo='" + getAccountNo() + '\'' +
                ", customerId='" + getCustomerId() + '\'' +
                ", type=" + getType() +
                ", balance=" + getBalance() +
                '}';
    }

}

