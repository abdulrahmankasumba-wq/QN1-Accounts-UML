package com.communitybank;


public abstract class Account implements Statement {
   
    protected String accountNo;
    
   
    protected double balance;

    
    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.printf("Deposited $%.2f into Account %s. New Balance: $%.2f%n", amount, this.accountNo, this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    
    public abstract boolean withdraw(double amount);

    
    public double getBalance() {
        return this.balance;
    }

    
    @Override
    public String generateStatement() {
        return String.format("Account Statement%n-----------------%nAccount Number: %s%nBalance:        $%.2f", 
                this.accountNo, this.balance);
    }
}
