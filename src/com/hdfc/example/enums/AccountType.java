package com.hdfc.example.enums;

public enum AccountType {
    SAVINGS("Savings"),
    CURRENT("current");

    private final String displayType;

    AccountType(String displayType)
    {
        this.displayType = displayType;
    }

    public String getDisplayType() {
        return displayType;
    }

    @Override
    public String toString() {
        return "AccountType{" +
                "displayType='" + displayType + '\'' +
                '}';
    }
}
