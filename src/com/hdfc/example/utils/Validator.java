package com.hdfc.example.utils;
public class Validator {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    private static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
    private static final String CUSTOMER_ID_REGEX = "^CUST[0-9]{4}$";

    public static boolean isValidEmail(String email)
    {
        return email != null && email.matches(EMAIL_REGEX);
    }
    public static boolean isValidPhone(String phone)
    {
        return phone != null && phone.matches(PHONE_REGEX);
    }
    public static boolean isValidPassowrd(String password)
    {
        return password != null && password.matches(PASSWORD_REGEX);
    }
    public static boolean isValidCustomerId(String customerId)
    {
        return customerId != null && customerId.matches(CUSTOMER_ID_REGEX);
    }
}

