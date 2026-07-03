package com.communitybank;

import java.util.ArrayList;
import java.util.List;


public class Customer {
    /** The name of the customer. */
    private String name;

    /** The list of accounts owned by the customer. */
    private List<Account> accounts;

   
    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

   
    public void addAccount(Account a) {
        if (a != null) {
            this.accounts.add(a);
            System.out.printf("Account %s added to customer %s.%n", a.accountNo, this.name);
        }
    }

    
    public double totalWorth() {
        double total = 0.0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }

    
    public void printAllStatements() {
        System.out.printf("=======================================%n");
        System.out.printf("Customer Statements for: %s%n", this.name);
        System.out.printf("=======================================%n");
        for (Account acc : accounts) {
            System.out.println(acc.generateStatement());
            System.out.println("---------------------------------------");
        }
        System.out.printf("Total Customer Worth: $%.2f%n", totalWorth());
        System.out.printf("=======================================%n");
    }
}
