package com.hdfc.example.entities;

import com.hdfc.example.utils.Validator;

import java.time.LocalDate;
import java.util.Objects;

public class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private String password;
    private LocalDate dateofBirth;

    public Customer() {
    }

    public Customer(String customerId, String name, String phone, String email, String password, LocalDate dateofBirth) {

        if (!Validator.isValidCustomerId(customerId)) {
            throw new IllegalArgumentException("Invalid customer Id format! Expected: CUST####. ");
        }
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format! ");
        }
        if (!Validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number format!(10 digits required) ");
        }
        if (!Validator.isValidPassowrd(password)) {
            throw new IllegalArgumentException(" Password must be atleast 8 characters(Upper, lower, digit & special characters)");
        }


        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.dateofBirth = dateofBirth;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateofBirth() {
        return dateofBirth;
    }

    public void setDateofBirth(LocalDate dateofBirth) {
        this.dateofBirth = dateofBirth;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", dateofBirth=" + dateofBirth +
                '}';
    }
    @Override
    public boolean equals(Object obj)
    {
        if(obj == null)
        {
            return false;
        }
        Customer customer = (Customer) obj;
        return Objects.equals(customerId, customer.customerId) && Objects.equals(email, customer.email);
    }

    @Override
    public int hashCode(){
        return Objects.hash(customerId, email);
    }
}
