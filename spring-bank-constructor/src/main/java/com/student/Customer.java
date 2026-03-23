package com.student;

public class Customer {

    private String customerId;
    private String name;
    private Account account;

    // Constructor DI
    public Customer(String customerId, String name, Account account) {
        this.customerId = customerId;
        this.name = name;
        this.account = account;
    }

    // ✅ THIS METHOD MUST EXIST
    public void print() {
        System.out.println(
            customerId + " | " + name + " | " + account
        );
    }
}
