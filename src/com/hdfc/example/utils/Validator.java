package com.hdfc.example.utils;
import java.time.LocalDate;
import java.time.Period;

public class Validator {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    private static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
    private static final String CUSTOMER_ID_REGEX = "^CUST[0-9]{4}$";
    private static final String NAME_REGEX = "^[A-Za-z ]+$";

    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches(PHONE_REGEX);
    }

    public static boolean isValidPassowrd(String password) {
        return password != null && password.matches(PASSWORD_REGEX);
    }

    public static boolean isValidCustomerId(String custId) {
        return custId != null && custId.matches(CUSTOMER_ID_REGEX);
    }

    public static boolean isValidNAME(String name) {
        return name != null && name.matches(NAME_REGEX);
    }
    public static boolean isValidAge(LocalDate dateofBirth) {
        if (dateofBirth == null) return false;
        LocalDate today = LocalDate.now();
        return Period.between(dateofBirth, today).getYears() >= 18;
    }
}
