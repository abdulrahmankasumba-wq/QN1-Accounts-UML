package com.communitybank;


public class SavingsAccount extends Account {
    /** The interest rate applied to the balance (e.g., 0.05 for 5%). */
    private double rate;

    
    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        
        if (this.balance >= amount) {
            this.balance -= amount;
            System.out.printf("Withdrew $%.2f from Savings Account %s. New Balance: $%.2f%n", amount, this.accountNo, this.balance);
            return true;
        } else {
            System.out.printf("Withdrawal failed for Savings Account %s: Insufficient funds. Balance: $%.2f, Requested: $%.2f%n", 
                    this.accountNo, this.balance, amount);
            return false;
        }
    }

    
    public void addInterest() {
        double interest = this.balance * this.rate;
        this.balance += interest;
        System.out.printf("Interest of $%.2f applied at rate %.1f%% to Savings Account %s. New Balance: $%.2f%n", 
                interest, this.rate * 100, this.accountNo, this.balance);
    }

    
    @Override
    public String generateStatement() {
        return String.format("%s%nAccount Type:   Savings%nInterest Rate:  %.1f%%", 
                super.generateStatement(), this.rate * 100);
    }
}
